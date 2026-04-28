package restoran.database_restoran;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping(path="/pesanan")
public class PesananController {

    @Autowired
    private PesananRepository pesananRepository;

    @GetMapping(path="/add")
    public @ResponseBody String addPesanan (
            @RequestParam String pemesan, 
            @RequestParam String menu,
            @RequestParam Integer jumlah,
            @RequestParam Integer total) {
            
        Pesanan p = new Pesanan();
        p.setNamaPemesan(pemesan);
        p.setMenuPesanan(menu);
        p.setJumlah(jumlah);
        p.setTotalHarga(total);
        
        pesananRepository.save(p);
        
        return "Pesanan " + jumlah + " porsi " + menu + " atas nama " + pemesan + " berhasil dicatat dengan total Rp" + total;
    }

    @GetMapping(path="/all")
    public @ResponseBody Iterable<Pesanan> getAllPesanan() {
        return pesananRepository.findAll();
    }

    @GetMapping(path="/update")
    public @ResponseBody String updatePesanan (
            @RequestParam Integer id, 
            @RequestParam String pemesan, 
            @RequestParam String menu, 
            @RequestParam Integer jumlah, 
            @RequestParam Integer total) {
        
        Pesanan p = pesananRepository.findById(id).orElse(null);
        if (p != null) {
            p.setNamaPemesan(pemesan);
            p.setMenuPesanan(menu);
            p.setJumlah(jumlah);
            p.setTotalHarga(total);
            pesananRepository.save(p);
            return "Data pesanan dengan ID " + id + " berhasil diupdate.";
        }
        return "Pesanan dengan ID " + id + " tidak ditemukan.";
    }

    @GetMapping(path="/delete")
    public @ResponseBody String deletePesanan (@RequestParam Integer id) {
        pesananRepository.deleteById(id);
        return "Data pesanan dengan ID " + id + " berhasil dibatalkan/dihapus.";
    }
}