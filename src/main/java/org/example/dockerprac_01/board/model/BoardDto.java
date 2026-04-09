package org.example.dockerprac_01.board.model;

import lombok.Builder;
import lombok.Getter;
import org.springframework.data.domain.Page;

import java.util.List;


public class BoardDto {

    @Getter
    @Builder
    public static class Register{
        private String title;
        private String content;

        public Board toEntity(){
            return Board.builder()
                    .title(this.title)
                    .content(this.content)
                    .build();
        }
    }

    @Getter
    @Builder
    public static class RegRes {
        private Long idx;
        private String message;
        private String status;

        public static RegRes toDto (Board entity) {
            return RegRes.builder()
                    .status("success")
                    .message("게시글이 성공적으로 등록되었습니다.")
                    .idx(entity.getId())
                    .build();
        }
    }

    @Getter
    @Builder
    public static class GetRes {
        private Long idx;
        private String title;
        private String content;

        public static GetRes toDto (Board entity) {
            return GetRes.builder()
                    .idx(entity.getId())
                    .title(entity.getTitle())
                    .content(entity.getContent())
                    .build();
        }
    }


    @Getter
    @Builder
    public static class ListRes {
        private Long idx;
        private String title;
        private String content;

        public static ListRes toDto (Board entity) {
            return ListRes.builder()
                    .idx(entity.getId())
                    .title(entity.getTitle())
                    .content(entity.getContent())
                    .build();
        }
    }

    @Getter
    @Builder
    public static class PageRes{
        private List<ListRes> boardList;
        private int totalPage;
        private long totalCount;
        private int currentPage;
        private int currentSize;

        public static PageRes toDto (Page<Board> result) {
            return  PageRes.builder()
                    .boardList(result.get().map(entity->BoardDto.ListRes.toDto(entity)).toList())
                    .build();
        }
    }

}
