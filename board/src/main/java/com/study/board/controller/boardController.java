package com.study.board.controller;

import com.study.board.entity.Board;
import com.study.board.service.BoardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class boardController {

    @Autowired
    private BoardService boardService;
//    @GetMapping 어떤 url로 접근 할 건지 지정해주는
    @GetMapping("/board/write")//local host:8090/board/wirte 로 접속 해야지 보여줌
    public String boardwriteForm(){

        return "boardwrite";
    }
    @PostMapping("/board/writepro")
    public String boardWritePro(Board board){

        boardService.write(board);

        return"";

    }
    @GetMapping("/board/list")
    public String boardList(Model model){

        model.addAttribute("list",boardService.boardlist());

        return "boardlist";
    }

    @GetMapping("/board/view")//localhost:8090/board/view?id=1
    public String boardView(Model model,Integer id){

        model.addAttribute("board",boardService.boardview(id));
        return "boardview";
    }
}
