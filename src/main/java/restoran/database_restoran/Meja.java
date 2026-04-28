package restoran.database_restoran;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Meja {
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer id;
    
    private Integer nomorMeja;
    private Integer kapasitas; 
    private String status;    

    public Integer getId() {
        return id; 
    }

    public void setId(Integer id) { 
        this.id = id; 
    }

    public Integer getNomorMeja() { 
        return nomorMeja; 
    }
    public void setNomorMeja(Integer nomorMeja) {
        this.nomorMeja = nomorMeja;
    }

    public Integer getKapasitas() { 
        return kapasitas; 
    }
    public void setKapasitas(Integer kapasitas) { 
        this.kapasitas = kapasitas; 
    }

    public String getStatus() { 
        return status; 
    }
    public void setStatus(String status) { 
        this.status = status; 
    }
}