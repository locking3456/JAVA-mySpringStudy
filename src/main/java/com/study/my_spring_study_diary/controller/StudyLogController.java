package com.study.my_spring_study_diary.controller;

import com.study.global.common.ApiResponse;
import com.study.my_spring_study_diary.dto.request.PageRequest;
import com.study.my_spring_study_diary.dto.request.PageResponse;
import com.study.my_spring_study_diary.dto.request.StudyLogCreateRequest;
import com.study.my_spring_study_diary.dto.request.StudyLogUpdateRequest;
import com.study.my_spring_study_diary.dto.response.StudyLogDeleteResponse;
import com.study.my_spring_study_diary.dto.response.StudyLogResponse;
import com.study.my_spring_study_diary.service.StudyLogService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("api/v1/logs")
public class StudyLogController {

    private final StudyLogService studyLogService;


    public StudyLogController(StudyLogService studyLogService) {
        this.studyLogService = studyLogService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<StudyLogResponse>> createStudyLog(
            @RequestBody StudyLogCreateRequest request) {

        // Service 호출하여 학습 일지 생성
        StudyLogResponse response = studyLogService.createStudyLog(request);

        // 201 Created 상태 코드와 함께 응답
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(response));
    }

    @GetMapping
    public List<StudyLogResponse> getAllStudyLogs(){
        return studyLogService.getAllStudyLogs();
    }

    @GetMapping("/{id}")
    public StudyLogResponse getStudyLogById( @PathVariable Long id){
        return studyLogService.getStudyLogById(id);
    }

    @GetMapping("/date/{date}")
    public List<StudyLogResponse> getStudyLogsByDate(@PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate date){
        return studyLogService.getStudyLogsByDate(date);
    }

    @GetMapping("/category/{category}")
    public List<StudyLogResponse> getStudyLogsByCategory(
            @PathVariable String category) {
        // Service 호출하여 카테고리로 학습 일지 조회
        return studyLogService.getStudyLogsByCategory(category);
    }

    /**
     * 페이징 처리된 학습 일지 목록 조회
     * GET /api/v1/logs/page?page=0&size=10&sortBy=createdAt&sortDirection=DESC
     */
    @GetMapping("/page")
    public PageResponse<StudyLogResponse> getStudyLogsWithPaging(
            @ModelAttribute PageRequest pageRequest) {

        return studyLogService.getStudyLogsWithPaging(pageRequest);
    }

    /**
     * 카테고리별 페이징 조회
     * GET /api/v1/logs/category/{category}/page?page=0&size=5
     */
    @GetMapping("/category/{category}/page")
    public PageResponse<StudyLogResponse> getStudyLogsByCategoryWithPaging(
            @PathVariable String category,
            @ModelAttribute PageRequest pageRequest) {

        return studyLogService.getStudyLogsByCategoryWithPaging(category, pageRequest);
    }


    /**
     * 학습 일지 수정
     * PUT /api/v1/logs/{id}
     *
     * @PutMapping: PUT 요청을 처리하는 어노테이션
     * 리소스의 전체 또는 일부를 수정할 때 사용
     * @PathVariable: URL의 {id} 부분을 파라미터로 받음
     * @RequestBody: HTTP Body의 JSON을 객체로 변환
     */
    @PutMapping("/{id}")
    public  ResponseEntity<ApiResponse<StudyLogResponse>> updateStudyLog(
            @PathVariable Long id,
            @RequestBody StudyLogUpdateRequest request) {

        StudyLogResponse response = studyLogService.updateStudyLog(id, request);

        return ResponseEntity.ok(ApiResponse.success(response));
    }


    // ========== DELETE ==========

    /**
     * 학습 일지 삭제 API
     *
     * DELETE /api/v1/logs/{id}
     *
     * @param id 삭제할 학습 일지 ID
     * @return 삭제 결과
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<StudyLogDeleteResponse>> deleteStudyLog(
            @PathVariable Long id) {

        StudyLogDeleteResponse response = studyLogService.deleteStudyLog(id);
        return ResponseEntity.ok(ApiResponse.success(response));
    }
}



