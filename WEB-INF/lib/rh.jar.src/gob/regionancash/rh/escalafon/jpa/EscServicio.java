/*    */ package gob.regionancash.rh.escalafon.jpa;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ import java.util.List;
/*    */ import javax.persistence.Basic;
/*    */ import javax.persistence.Column;
/*    */ import javax.persistence.Entity;
/*    */ import javax.persistence.Id;
/*    */ import javax.persistence.OneToMany;
/*    */ import javax.persistence.Table;
/*    */ import javax.xml.bind.annotation.XmlTransient;
/*    */ 
/*    */ @Entity
/*    */ @Table(name = "esc_servicios")
/*    */ public class EscServicio
/*    */   implements Serializable
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   @Id
/*    */   @Basic(optional = false)
/*    */   @Column(name = "id_servicio")
/*    */   private Integer idServicio;
/*    */   @Basic(optional = false)
/*    */   @Column(name = "servicio")
/*    */   private String servicio;
/*    */   @OneToMany(mappedBy = "escServicio")
/*    */   private List<EscContratoOtro> escContratosOtrosList;
/*    */   @OneToMany(mappedBy = "escServicio")
/*    */   private List<EscCarreraLaboral> escCarreraLaboralList;
/*    */   
/*    */   public EscServicio() {}
/*    */   
/*    */   public EscServicio(Integer idServicio) {
/* 34 */     this.idServicio = idServicio;
/*    */   }
/*    */   
/*    */   public EscServicio(Integer idServicio, String servicio) {
/* 38 */     this.idServicio = idServicio;
/* 39 */     this.servicio = servicio;
/*    */   }
/*    */   
/*    */   public Integer getIdServicio() {
/* 43 */     return this.idServicio;
/*    */   }
/*    */   
/*    */   public void setIdServicio(Integer idServicio) {
/* 47 */     this.idServicio = idServicio;
/*    */   }
/*    */   
/*    */   public String getServicio() {
/* 51 */     return this.servicio;
/*    */   }
/*    */   
/*    */   public void setServicio(String servicio) {
/* 55 */     this.servicio = servicio;
/*    */   }
/*    */   
/*    */   @XmlTransient
/*    */   public List<EscContratoOtro> getEscContratosOtrosList() {
/* 60 */     return this.escContratosOtrosList;
/*    */   }
/*    */   
/*    */   public void setEscContratosOtrosList(List<EscContratoOtro> escContratosOtrosList) {
/* 64 */     this.escContratosOtrosList = escContratosOtrosList;
/*    */   }
/*    */   
/*    */   @XmlTransient
/*    */   public List<EscCarreraLaboral> getEscCarreraLaboralList() {
/* 69 */     return this.escCarreraLaboralList;
/*    */   }
/*    */   
/*    */   public void setEscCarreraLaboralList(List<EscCarreraLaboral> escCarreraLaboralList) {
/* 73 */     this.escCarreraLaboralList = escCarreraLaboralList;
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 78 */     int hash = 0;
/* 79 */     hash += (this.idServicio != null) ? this.idServicio.hashCode() : 0;
/* 80 */     return hash;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean equals(Object object) {
/* 86 */     if (!(object instanceof EscServicio)) {
/* 87 */       return false;
/*    */     }
/* 89 */     EscServicio other = (EscServicio)object;
/* 90 */     if ((this.idServicio == null && other.idServicio != null) || (this.idServicio != null && !this.idServicio.equals(other.idServicio))) {
/* 91 */       return false;
/*    */     }
/* 93 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 98 */     return "org.jsuns.escalafon.jpa.EscServicios[ idServicio=" + this.idServicio + " ]";
/*    */   }
/*    */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/EscServicio.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */