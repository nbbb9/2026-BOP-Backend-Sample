package org.bop.api.video;

import lombok.RequiredArgsConstructor;
import org.bop.api.base.enums.ErrorCode;
import org.bop.api.base.exceptions.CustomException;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.core.io.support.ResourceRegion;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
@RequiredArgsConstructor
public class VideoService {

    private static final String VIDEO_PATH = "/Users/lyw/Desktop/video.mp4";
    private static final long CHUNK_SIZE = 1024 * 1024; // 1MB

    public ResponseEntity<Resource> downloadVideo() throws IOException {
        Path path = Paths.get(VIDEO_PATH);
        Resource resource = new UrlResource(path.toUri());

        if (!resource.exists() || !resource.isReadable()) {
            throw new CustomException(ErrorCode.RESOURCE_NOT_FOUND);
        }

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"downloaded_video.mp4\"")
                .contentType(MediaType.parseMediaType("video/mp4"))
                .body(resource);
    }

    public ResponseEntity<ResourceRegion> streamingVideo(String rangeHeader) throws IOException {
        Path path = Paths.get(VIDEO_PATH);
        Resource resource = new FileSystemResource(path);

        if (!resource.exists()) {
            throw new RuntimeException("File not found");
        }

        long contentLength = resource.contentLength();
        ResourceRegion region;

        // 구간 계산 로직
        if (rangeHeader != null) {
            long start = 0;
            long end = 0;
            try {
                // "bytes=0-" 포맷 파싱
                String[] ranges = rangeHeader.replace("bytes=", "").split("-");
                start = Long.parseLong(ranges[0]);

                if (ranges.length > 1 && !ranges[1].isEmpty()) {
                    end = Long.parseLong(ranges[1]);
                } else {
                    end = Math.min(start + CHUNK_SIZE - 1, contentLength - 1);
                }
                long rangeLength = Math.min(CHUNK_SIZE, end - start + 1);
                region = new ResourceRegion(resource, start, rangeLength);
            } catch (Exception e) {
                // 파싱 실패 시 기본 구간 설정
                region = new ResourceRegion(resource, 0, Math.min(CHUNK_SIZE, contentLength));
            }
        } else {
            // 헤더 없으면 처음부터
            region = new ResourceRegion(resource, 0, Math.min(CHUNK_SIZE, contentLength));
        }

        // 206 응답 생성 후 리턴
        return ResponseEntity.status(HttpStatus.PARTIAL_CONTENT)
                .contentType(MediaTypeFactory.getMediaType(resource).orElse(MediaType.APPLICATION_OCTET_STREAM))
                .body(region);
    }

}