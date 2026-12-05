/*    */ package gob.regionancash.hd.jpa;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ import javax.persistence.Basic;
/*    */ import javax.persistence.Column;
/*    */ import javax.persistence.Entity;
/*    */ import javax.persistence.GeneratedValue;
/*    */ import javax.persistence.GenerationType;
/*    */ import javax.persistence.Id;
/*    */ import javax.persistence.Table;
/*    */ import javax.validation.constraints.NotNull;
/*    */ import javax.validation.constraints.Size;
/*    */ 
/*    */ @Entity
/*    */ @Table(name = "per_cargo_laboral")
/*    */ public class PerCargoLaboral
/*    */   implements Serializable
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   @Id
/*    */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*    */   @Basic(optional = false)
/*    */   @Column(name = "id_cargo")
/*    */   private Integer idCargo;
/*    */   @Basic(optional = false)
/*    */   @NotNull
/*    */   @Size(min = 1, max = 100)
/*    */   @Column(name = "cargo_laboral")
/*    */   private String cargoLaboral;
/*    */   
/*    */   public PerCargoLaboral() {}
/*    */   
/*    */   public PerCargoLaboral(Integer idCargo) {
/* 34 */     this.idCargo = idCargo;
/*    */   }
/*    */   
/*    */   public PerCargoLaboral(Integer idCargo, String cargoLaboral) {
/* 38 */     this.idCargo = idCargo;
/* 39 */     this.cargoLaboral = cargoLaboral;
/*    */   }
/*    */   
/*    */   public Integer getIdCargo() {
/* 43 */     return this.idCargo;
/*    */   }
/*    */   
/*    */   public void setIdCargo(Integer idCargo) {
/* 47 */     this.idCargo = idCargo;
/*    */   }
/*    */   
/*    */   public String getCargoLaboral() {
/* 51 */     return this.cargoLaboral;
/*    */   }
/*    */   
/*    */   public void setCargoLaboral(String cargoLaboral) {
/* 55 */     this.cargoLaboral = cargoLaboral;
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 60 */     int hash = 0;
/* 61 */     hash += (this.idCargo != null) ? this.idCargo.hashCode() : 0;
/* 62 */     return hash;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean equals(Object object) {
/* 68 */     if (!(object instanceof PerCargoLaboral)) {
/* 69 */       return false;
/*    */     }
/* 71 */     PerCargoLaboral other = (PerCargoLaboral)object;
/* 72 */     if ((this.idCargo == null && other.idCargo != null) || (this.idCargo != null && !this.idCargo.equals(other.idCargo))) {
/* 73 */       return false;
/*    */     }
/* 75 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 80 */     return "gob.regionancash.hd.jpa.PerCargoLaboral[ idCargo=" + this.idCargo + " ]";
/*    */   }
/*    */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/hd/jpa/PerCargoLaboral.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */