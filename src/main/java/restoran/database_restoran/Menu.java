package restoran.database_restoran;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity 
public class Menu {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer id;
    
    private String namaMenu;
    private Integer harga;

    public Integer getId() { 
        return id; 
    }
    public void setId(Integer id) { 
        this.id = id; 
    }
    
    public String getNamaMenu() { 
        return namaMenu; 
    }
    public void setNamaMenu(String namaMenu) { 
        this.namaMenu = namaMenu; 
    }
    
    public Integer getHarga() { 
        return harga; 
    }
    public void setHarga(Integer harga) { 
        this.harga = harga; 
    }
}