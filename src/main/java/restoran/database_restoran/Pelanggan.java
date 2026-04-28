package restoran.database_restoran;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Pelanggan {
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer id;
    
    private String nama;
    private String noHp;
    private Integer memberPoint; 
    public Integer getId() { 
        return id; 
    }
    public void setId(Integer id) { 
        this.id = id; 
    }
    
    public String getNama() { 
        return nama; 
    }
    public void setNama(String nama) { 
        this.nama = nama; 
    }
    
    public String getNoHp() { 
        return noHp; 
    }
    public void setNoHp(String noHp) { 
        this.noHp = noHp; 
    }

    public Integer getMemberPoint() { 
        return memberPoint; 
    }
    public void setMemberPoint(Integer memberPoint) { 
        this.memberPoint = memberPoint; 
    }
}