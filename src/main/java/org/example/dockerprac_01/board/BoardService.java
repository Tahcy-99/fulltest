package org.example.dockerprac_01.board;

import lombok.RequiredArgsConstructor;
import org.example.dockerprac_01.board.model.Board;
import org.example.dockerprac_01.board.model.BoardDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BoardService {
    private final BoardRepository boardRepository;

    public BoardDto.RegRes reg(BoardDto.Register dto) {
        Board res = boardRepository.save(dto.toEntity());
        return BoardDto.RegRes.toDto(res);
    }

    public BoardDto.PageRes list(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size);
        Page<Board> res = boardRepository.findAll(pageRequest);
        return BoardDto.PageRes.toDto(res);
    }

    public BoardDto.RegRes read(Long idx) {
        Board res = boardRepository.findById(idx).orElseThrow();
        return BoardDto.RegRes.toDto(res);
    }
}
