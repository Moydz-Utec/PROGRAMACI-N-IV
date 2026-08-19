/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.unidad1.pro4u1.service;

import com.unidad1.pro4u1.domain.Albums;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 *
 * @author LAB
 */
@Service
public class AlbumsService {
    
    public List<Albums> buscarAlbums(){
        List<Albums> album = new ArrayList<>();
        album.add(new Albums("Kill 'Em All", "Primer álbum de Metallica, publicado por el sello independiente Megaforce Records.", "https://www.emp-online.com/dw/image/v2/BBQV_PRD/on/demandware.static/-/Sites-master-emp/default/dwbe5ab589/images/2/7/8/2/278216a-emp.jpg?sfrm=png"));
        album.add(new Albums("…And Justice for All", "El cuarto álbum de la banda contiene nueve canciones.", "https://enterprise-ecommerce-store-images.freetls.fastly.net/resize?u=aHR0cHM6Ly9lY29tbWVyY2UtcHVibGljLWFzc2V0cy5zdG9yYWdlLmdvb2dsZWFwaXMuY29tLzA3MGI5MWQ5LTQxYzAtNDVhYi05Zjc2LWVjM2I4M2IxNmFlMS8yMDIzLzgvMTcvMjAvMzUvMmYwYzMyYzctNGY5MS00Zjk0LTk4YzEtZWVlZjFiZmI2Mzhm&mode=contain&width=1200&v=1"));
        album.add(new Albums("The Black Album", "El quinto álbum de Metallica es comúnmente conocido como “El Álbum Negro” por su portada.", "https://i.ebayimg.com/images/g/Cn4AAeSwxVVpnpKx/s-l1200.jpg"));
        album.add(new Albums("Master Of Puppets", "Tercer álbum de Metallica fue el primero en su carrera publicado por Elektra Records.", "https://upload.wikimedia.org/wikipedia/en/b/b2/Metallica_-_Master_of_Puppets_cover.jpg?utm_source=en.wikipedia.org&utm_campaign=index&utm_content=original"));
        album.add(new Albums("Rust In Peace", "Cuarto álbum de estudio de la banda estadounidense de thrash metal Megadeth", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTp13rIjfB2SZqMkaWHNWEXJeh2oYJKrH2uqfOdpoF_YulPQkm7JbD4_XY&s=10"));
        album.add(new Albums("The Book of Souls", "Decimosexto álbum de estudio de la banda británica de heavy metal Iron Maiden.", "https://i.pinimg.com/736x/99/50/eb/9950eb5817f052fa96272508a1be21d7.jpg"));
        album.add(new Albums("Abnormalize", "Segundo sencillo principal de Ling Tosite Sigure.", "https://static.wikitide.net/bandoriwiki/1/15/Abnormalize_Game_Cover.png"));
        album.add(new Albums("The Bodyguard", "Es la banda sonora de la película El guardaespaldas, estrenada el 17 de noviembre de 1992.", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTHX2UVcYK7P15yqr5UMGLFASZRwolesfOdDW3uKpp6e8-iM4i7Y0nQMBkE&s=10"));
        
        return album;
    }
    
}
