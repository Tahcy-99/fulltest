package org.example.dockerprac_01.board;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.example.dockerprac_01.board.model.BoardDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/board")
@RequiredArgsConstructor

public class BoardController {
    private final BoardService boardService;

    @PostMapping("/reg")
    public ResponseEntity<BoardDto.RegRes> reg(@RequestBody BoardDto.Register dto){
        BoardDto.RegRes res = boardService.reg(dto);
        return ResponseEntity.ok(res);
    }

    @GetMapping("/list")
    public ResponseEntity list(@RequestParam(required = true, defaultValue = "0") int page,
                               @RequestParam(required = true, defaultValue = "20") int size){
        BoardDto.PageRes dto = boardService.list(page, size);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/read")
    public ResponseEntity read(@RequestParam(required = true, defaultValue = "1") Long idx){
        BoardDto.RegRes res = boardService.read(idx);
        return ResponseEntity.ok(res);
    }
}
