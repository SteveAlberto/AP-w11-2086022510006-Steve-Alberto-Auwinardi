package restoran.database_restoran;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping(path="/karyawan") 
public class KaryawanController {

    @Autowired
    private KaryawanRepository karyawanRepository;

    @GetMapping(path="/add")
    public @ResponseBody String addKaryawan (
            @RequestParam String nama, 
            @RequestParam String posisi) {
            
        Karyawan k = new Karyawan();
        k.setNama(nama);
        k.setPosisi(posisi);
        
        karyawanRepository.save(k);
        
        return "Berhasil mendaftarkan karyawan: " + nama + " sebagai " + posisi;
    }

    @GetMapping(path="/all")
    public @ResponseBody Iterable<Karyawan> getAllKaryawan() {
        return karyawanRepository.findAll();
    }

    @GetMapping(path="/update")
    public @ResponseBody String updatePosisiKaryawan (
            @RequestParam Integer id, 
            @RequestParam String posisiBaru,
            @RequestParam String namaBaru) {
            
        Karyawan k = karyawanRepository.findById(id).orElse(null);
        if (k != null) {
            k.setPosisi(posisiBaru);
            k.setNama(namaBaru);
            karyawanRepository.save(k);
            return "Posisi karyawan berhasil diupdate menjadi " + posisiBaru + " dan nama menjadi " + namaBaru;
        }
        return "Karyawan tidak ditemukan!";
    }

    @GetMapping(path="/delete")
    public @ResponseBody String deleteKaryawan (@RequestParam Integer id) {
        karyawanRepository.deleteById(id);
        return "Data karyawan berhasil dihapus.";
    }
}