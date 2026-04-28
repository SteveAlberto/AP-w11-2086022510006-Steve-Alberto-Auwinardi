package restoran.database_restoran;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Pesanan {
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer id;
    
    private String namaPemesan;
    private String menuPesanan;
    private Integer jumlah;
    private Integer totalHarga;

    public Integer getId() { 
        return id; 
    }
    public void setId(Integer id) { 
        this.id = id; 
    }

    public String getNamaPemesan() { 
        return namaPemesan; 
    }
    public void setNamaPemesan(String namaPemesan) { 
        this.namaPemesan = namaPemesan; 
    }

    public String getMenuPesanan() { 
        return menuPesanan; 
    }
    public void setMenuPesanan(String menuPesanan) { 
        this.menuPesanan = menuPesanan; 
    }

    public Integer getJumlah() { 
        return jumlah; 
    }
    public void setJumlah(Integer jumlah) { 
        this.jumlah = jumlah; 
    }

    public Integer getTotalHarga() { 
        return totalHarga; 
    }
    public void setTotalHarga(Integer totalHarga) { 
        this.totalHarga = totalHarga; 
    }
}