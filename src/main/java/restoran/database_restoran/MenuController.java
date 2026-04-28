package restoran.database_restoran;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping(path="/menu") 
public class MenuController {

    @Autowired 
    private MenuRepository menuRepository;

    @GetMapping(path="/add")
    public @ResponseBody String addMenu (
            @RequestParam String namaMenu, 
            @RequestParam Integer harga) {
        
        Menu m = new Menu();
        m.setNamaMenu(namaMenu);
        m.setHarga(harga);
        
        menuRepository.save(m);
        
        return "Berhasil menambah menu: " + namaMenu + " dengan harga Rp" + harga;
    }

    @GetMapping(path="/all")
    public @ResponseBody Iterable<Menu> getAllMenu() {
        return menuRepository.findAll();
    }

    @GetMapping(path="/update")
    public @ResponseBody String updateMenu (@RequestParam Integer id, @RequestParam String namaMenuBaru, @RequestParam Integer hargaBaru) {
        Menu m = menuRepository.findById(id).orElse(null); 
        if(m != null){
            m.setNamaMenu(namaMenuBaru);
            m.setHarga(hargaBaru);
            menuRepository.save(m);
            return "Berhasil update menu menjadi: " + namaMenuBaru + " dengan harga Rp" + hargaBaru;
        }
        return "Menu tidak ditemukan!";
    }

    @GetMapping(path="/delete")
    public @ResponseBody String deleteMenu (@RequestParam Integer id) {
        menuRepository.deleteById(id);
        return "Data menu dengan ID " + id + " berhasil dihapus.";
    }
}