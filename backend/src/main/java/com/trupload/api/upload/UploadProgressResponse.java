package com.trupload.api.upload;

public record UploadProgressResponse(
        boolean complete,
        Stage rtr,
        Stage rte,
        Stage mainframe) {

    public record Stage(String status, int completed, int total) {
    }
}
