package restoran.database_restoran;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping(path="/meja")
public class MejaController {

    @Autowired
    private MejaRepository mejaRepository;

    // CREATE (Dinamis)
    @GetMapping(path="/add")
    public @ResponseBody String addMeja (
            @RequestParam Integer nomor, 
            @RequestParam Integer kapasitas,
            @RequestParam String status) {
            
        Meja m = new Meja();
        m.setNomorMeja(nomor);
        m.setKapasitas(kapasitas);
        m.setStatus(status);
        
        mejaRepository.save(m);
        
        return "Meja nomor " + nomor + " (Kapasitas: " + kapasitas + " orang) berhasil ditambahkan dengan status: " + status;
    }

    // READ
    @GetMapping(path="/all")
    public @ResponseBody Iterable<Meja> getAllMeja() {
        return mejaRepository.findAll();
    }

    // UPDATE STATUS
    @GetMapping(path="/update-status")
    public @ResponseBody String updateStatusMeja (
            @RequestParam Integer id, 
            @RequestParam String statusBaru) {
            
        Meja m = mejaRepository.findById(id).orElse(null);
        if (m != null) {
            m.setStatus(statusBaru);
            mejaRepository.save(m);
            return "Status meja berhasil diubah menjadi: " + statusBaru;
        }
        return "Meja tidak ditemukan!";
    }

    // DELETE
    @GetMapping(path="/delete")
    public @ResponseBody String deleteMeja (@RequestParam Integer id) {
        mejaRepository.deleteById(id);
        return "Data meja berhasil dihapus.";
    }
}