package com.unidad1.pro4u1.controller;

import com.unidad1.pro4u1.domain.Albums;
import com.unidad1.pro4u1.service.AlbumsService;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class CartasController {
    
    private final AlbumsService albumsS;

    public CartasController(AlbumsService albumsS) {
        this.albumsS = albumsS;
    }
    
    
    @RequestMapping("/")
    public String listarController(Model modelo){
        List<Albums> albums=albumsS.buscarAlbums();
        modelo.addAttribute("albumC", albums);
        return "home";
    }
}
