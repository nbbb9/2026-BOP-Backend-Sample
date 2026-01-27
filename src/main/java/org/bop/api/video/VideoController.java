package org.bop.api.video;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.bop.api.base.response.ApiResponse;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.ResourceRegion;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@Slf4j
@RequestMapping("/v1/video")
@RestController
@RequiredArgsConstructor
@Tag(name = "Video API", description = "Video 관련 API Example")
public class VideoController {

    private final VideoService videoService;

    @GetMapping("/download")
    @Operation(summary = "동영상 다운로드", description = "동영상 파일을 다운로드합니다.")
    public ResponseEntity<Resource> downloadVideo() throws IOException {
        return videoService.downloadVideo();
    }

    @GetMapping("/stream")
    @Operation(summary = "동영상 스트리밍", description = "동영상 파일을 스트리밍합니다.")
    public ResponseEntity<ResourceRegion> streamingVideo(
            @RequestHeader(value = HttpHeaders.RANGE, required = false) String rangeHeader
    ) throws IOException{
        return videoService.streamingVideo(rangeHeader);
    }

}
