package com.study.my_spring_study_diary.dto.request;

public class PageRequest {
    private  static final int MAX_SIZE =100;

    private int page =0;
    private int size = 10;
    private String sortBy = "createdAt";
    private String sortDirection = "DESC";

    public PageRequest(){};

    // Getter/Setter
    public int getPage() {
        return page < 0 ? 0 : page;
    }

    public int getSize(){
        return  size<0 ? 10 : Math.min(size,MAX_SIZE);
    }

    public String getSortBy() { return sortBy; }
    public String getSortDirection() { return sortDirection; }

    public void setPage(int page) { this.page = page; }
    public void setSize(int size) { this.size = size; }
    public void setSortBy(String sortBy) { this.sortBy = sortBy; }
    public void setSortDirection(String sortDirection) {
        this.sortDirection = sortDirection;
    }

    // 시작 인덱스 계산
    public int getOffset() {
        return page * size;
    }
}
