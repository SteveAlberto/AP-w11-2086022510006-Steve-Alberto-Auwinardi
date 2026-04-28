package restoran.database_restoran;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping(path="/pelanggan") 
public class PelangganController {

    @Autowired
    private PelangganRepository pelangganRepository;

    @GetMapping(path="/add")
    public @ResponseBody String addPelanggan (
            @RequestParam String nama, 
            @RequestParam String noHp, 
            @RequestParam Integer poin) {
            
        Pelanggan p = new Pelanggan();
        p.setNama(nama);
        p.setNoHp(noHp);
        p.setMemberPoint(poin);
        pelangganRepository.save(p);
        
        return "Berhasil mendaftarkan pelanggan: " + nama + " dengan " + poin + " poin.";
    }

    @GetMapping(path="/all")
    public @ResponseBody Iterable<Pelanggan> getAllPelanggan() {
        return pelangganRepository.findAll();
    }

    @GetMapping(path="/update")
    public @ResponseBody String updatePelanggan (
            @RequestParam Integer id, 
            @RequestParam String nama, 
            @RequestParam String noHp, 
            @RequestParam Integer poin) {
        
        Pelanggan p = pelangganRepository.findById(id).orElse(null);
        if (p != null) {
            p.setNama(nama);
            p.setNoHp(noHp);
            p.setMemberPoint(poin);
            pelangganRepository.save(p);
            return "Data pelanggan dengan ID " + id + " berhasil diupdate.";
        }
        return "Pelanggan dengan ID " + id + " tidak ditemukan.";
    }

    @GetMapping(path="/delete")
    public @ResponseBody String deletePelanggan (@RequestParam Integer id) {
        pelangganRepository.deleteById(id);
        return "Data pelanggan dengan ID " + id + " berhasil dihapus.";
    }
}