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
        album.add(new Albums("Kill 'Em All", "Primer álbum de Metallica, publicado por el sello independiente Megaforce Records.", "https://cdn.media.amplience.net/i/metallica/kill-em-all_cover"));
        album.add(new Albums("…And Justice for All", "El cuarto álbum de la banda contiene nueve canciones.", "https://cdn.media.amplience.net/i/metallica/and-justice-for-all_cover"));
        album.add(new Albums("The Black Album", "El quinto álbum de Metallica es comúnmente conocido como “El Álbum Negro” por su portada.", "https://cdn.media.amplience.net/i/metallica/the-black-album_cover"));
        album.add(new Albums("Master Of Puppets", "Tercer álbum de Metallica fue el primero en su carrera publicado por Elektra Records.", "https://cdn.media.amplience.net/i/metallica/master-of-puppets_cover?fmt=auto&maxW=1050"));
        album.add(new Albums("Rust In Peace", "Cuarto álbum de estudio de la banda estadounidense de thrash metal Megadeth", "https://www.megadeth.com/cdn/shop/files/RIP_1300.jpg?v=1750369172&width=360"));
        album.add(new Albums("The Book of Souls", "Decimosexto álbum de estudio de la banda británica de heavy metal Iron Maiden.", "https://www.ironmaiden.com/files/2024/08/16_TheBookOfSouls.jpg"));
        album.add(new Albums("Abnormalize", "Segundo sencillo principal de Ling Tosite Sigure.", "https://www.sonymusic.co.jp/adm_image/common/artist_image/70005000/70005451/jacket_image/30898.jpg?1787006279978"));
        album.add(new Albums("The Bodyguard", "Es la banda sonora de la película El guardaespaldas, estrenada el 17 de noviembre de 1992.", "https://cdn-p.smehost.net/sites/5bc7eb1a2a034f359ad99734583ec240/wp-content/uploads/2018/11/04_thebodyguard_v2-1024x1024.jpg"));
        
        return album;
    }
    
}
