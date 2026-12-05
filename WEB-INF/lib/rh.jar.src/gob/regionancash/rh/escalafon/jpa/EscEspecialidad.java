/*    */ package gob.regionancash.rh.escalafon.jpa;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ import javax.persistence.Basic;
/*    */ import javax.persistence.Column;
/*    */ import javax.persistence.Entity;
/*    */ import javax.persistence.Id;
/*    */ import javax.persistence.Table;
/*    */ import javax.xml.bind.annotation.XmlRootElement;
/*    */ 
/*    */ @Entity
/*    */ @Table(name = "esc_especialidad")
/*    */ @XmlRootElement
/*    */ public class EscEspecialidad
/*    */   implements Serializable
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   @Id
/*    */   @Basic(optional = false)
/*    */   @Column(name = "id_esp")
/*    */   private Short idEsp;
/*    */   @Basic(optional = false)
/*    */   @Column(name = "especialidad")
/*    */   private String especialidad;
/*    */   @Column(name = "abrev")
/*    */   private String abrev;
/*    */   
/*    */   public EscEspecialidad() {}
/*    */   
/*    */   public EscEspecialidad(Short idEsp) {
/* 31 */     this.idEsp = idEsp;
/*    */   }
/*    */   
/*    */   public EscEspecialidad(Short idEsp, String especialidad) {
/* 35 */     this.idEsp = idEsp;
/* 36 */     this.especialidad = especialidad;
/*    */   }
/*    */   
/*    */   public Short getIdEsp() {
/* 40 */     return this.idEsp;
/*    */   }
/*    */   
/*    */   public void setIdEsp(Short idEsp) {
/* 44 */     this.idEsp = idEsp;
/*    */   }
/*    */   
/*    */   public String getEspecialidad() {
/* 48 */     return this.especialidad;
/*    */   }
/*    */   
/*    */   public void setEspecialidad(String especialidad) {
/* 52 */     this.especialidad = especialidad;
/*    */   }
/*    */   
/*    */   public String getAbrev() {
/* 56 */     return this.abrev;
/*    */   }
/*    */   
/*    */   public void setAbrev(String abrev) {
/* 60 */     this.abrev = abrev;
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 65 */     int hash = 0;
/* 66 */     hash += (this.idEsp != null) ? this.idEsp.hashCode() : 0;
/* 67 */     return hash;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean equals(Object object) {
/* 73 */     if (!(object instanceof EscEspecialidad)) {
/* 74 */       return false;
/*    */     }
/* 76 */     EscEspecialidad other = (EscEspecialidad)object;
/* 77 */     if ((this.idEsp == null && other.idEsp != null) || (this.idEsp != null && !this.idEsp.equals(other.idEsp))) {
/* 78 */       return false;
/*    */     }
/* 80 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 85 */     return "org.jsuns.escalafon.jpa.EscEspecialidad[ idEsp=" + this.idEsp + " ]";
/*    */   }
/*    */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/EscEspecialidad.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */