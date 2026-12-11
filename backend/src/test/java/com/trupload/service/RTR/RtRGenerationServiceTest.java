package com.trupload.service.RTR;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.trupload.config.RtrProperties;

@ExtendWith(MockitoExtension.class)
class RtRGenerationServiceTest {

    @Mock
    private RemoteExecutionService remoteExecutionService;

    private RtrProperties properties;
    private RtRGenerationService service;

    @BeforeEach
    void setUp() {
        properties = new RtrProperties();
        properties.setRemoteServer("optmsctxman01qv");
        properties.setRemoteExecutablePath("D:/Program Files/Fleet Management/bin/ie.exe");
        properties.setOutputDirectory("D:/RTE/");
        properties.setFileExtension("rtr");
        properties.setPowerShellExecutable("powershell.exe");
        properties.setDatabaseUsername("csa");
        properties.setDatabasePassword("configured-secret");
        properties.setConnectionTimeoutSeconds(30);
        properties.setExecutionTimeoutSeconds(300);
        properties.setMainframeFtpHost("mvs1.cswg.com");
        properties.setMainframeFtpUsername("FTPTRANP");
        properties.setMainframeFtpPassword("configured-secret");
        properties.setMainframeFtpLrecl(316);
        properties.setMainframeFtpRecfm("FB");
        properties.setMainframeFtpBlockSize(31600);
        service = new RtRGenerationService(properties, remoteExecutionService);
    }

    @Test
    void buildsConfiguredRemoteOutputPathAndUsesSelectedDatabaseAsDsn() {
        when(remoteExecutionService.generateRtrFile(
                properties, "CSTRSB_QA", "0729S16", "D:\\RTE\\0729S16.rtr", "testuser"))
                .thenReturn("D:\\RTE\\0729S16.rtr");

        assertEquals("D:\\RTE\\0729S16.rtr", service.generate("CSTRSB_QA", "0729S16", "testuser"));

        verify(remoteExecutionService).generateRtrFile(
                properties, "CSTRSB_QA", "0729S16", "D:\\RTE\\0729S16.rtr", "testuser");
    }

    @Test
    void rejectsPathLikeRouteGroupBeforeRemoteExecution() {
        assertThrows(IllegalArgumentException.class,
                () -> service.generate("CSTRSB_QA", "..\\outside", "testuser"));

        verifyNoInteractions(remoteExecutionService);
    }

    @Test
    void requiresDatabaseCredentialsBeforeRemoteExecution() {
        properties.setDatabasePassword("");

        assertThrows(IllegalStateException.class,
                () -> service.generate("CSTRSB_QA", "0729S16", "testuser"));

        verifyNoInteractions(remoteExecutionService);
    }

    @Test
    void createsCombinedMainframeFileBeforeFtpTransfer() {
        when(remoteExecutionService.GenerateMainframeRtrFile(
                properties,
                List.of(
                        "D:\\RTE\\0729S16.rtr",
                        "D:\\RTE\\0729S17.rtr"),
                "D:\\RTE\\P.CS.WH.WVTRKWL.UPLOAD.rtr"))
                .thenReturn("D:\\RTE\\P.CS.WH.WVTRKWL.UPLOAD.rtr");

        assertEquals(
                "D:\\RTE\\P.CS.WH.WVTRKWL.UPLOAD.rtr",
                service.generateMainframeRtrFile(
                        List.of("0729S16", "0729S17"),
                        "WL",
                        "P"));

        verify(remoteExecutionService).GenerateMainframeRtrFile(
                properties,
                List.of(
                        "D:\\RTE\\0729S16.rtr",
                        "D:\\RTE\\0729S17.rtr"),
                "D:\\RTE\\P.CS.WH.WVTRKWL.UPLOAD.rtr");
    }

    @Test
    void requiresMainframeFtpCredentialsBeforeTransfer() {
        properties.setMainframeFtpPassword("");

        assertThrows(
                IllegalStateException.class,
                () -> service.generateMainframeRtrFile("0729S16", "WL"));

        verifyNoInteractions(remoteExecutionService);
    }

    @Test
    void requiresValidMainframeDatasetAttributesBeforeTransfer() {
        properties.setMainframeFtpLrecl(0);

        assertThrows(
                IllegalStateException.class,
                () -> service.generateMainframeRtrFile("0729S16", "WL"));

        verifyNoInteractions(remoteExecutionService);
    }

    @Test
    void usesTPrefixForQaMainframeFilename() {
        when(remoteExecutionService.GenerateMainframeRtrFile(
                properties,
                List.of("D:\\RTE\\0729S16.rtr"),
                "D:\\RTE\\T.CS.WH.WVTRKWL.UPLOAD.rtr"))
                .thenReturn("D:\\RTE\\T.CS.WH.WVTRKWL.UPLOAD.rtr");

        assertEquals(
                "D:\\RTE\\T.CS.WH.WVTRKWL.UPLOAD.rtr",
                service.generateMainframeRtrFile("0729S16", "WL", "T"));

        verify(remoteExecutionService).GenerateMainframeRtrFile(
                properties,
                List.of("D:\\RTE\\0729S16.rtr"),
                "D:\\RTE\\T.CS.WH.WVTRKWL.UPLOAD.rtr");
    }
}
