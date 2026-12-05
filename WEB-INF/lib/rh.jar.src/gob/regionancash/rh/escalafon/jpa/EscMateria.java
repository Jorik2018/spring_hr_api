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
/*    */ @Table(name = "esc_materia")
/*    */ @XmlRootElement
/*    */ public class EscMateria
/*    */   implements Serializable
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   @Id
/*    */   @Basic(optional = false)
/*    */   @Column(name = "id_materia")
/*    */   private Integer idMateria;
/*    */   @Basic(optional = false)
/*    */   @Column(name = "materia")
/*    */   private String materia;
/*    */   
/*    */   public EscMateria() {}
/*    */   
/*    */   public EscMateria(Integer idMateria) {
/* 29 */     this.idMateria = idMateria;
/*    */   }
/*    */   
/*    */   public EscMateria(Integer idMateria, String materia) {
/* 33 */     this.idMateria = idMateria;
/* 34 */     this.materia = materia;
/*    */   }
/*    */   
/*    */   public Integer getIdMateria() {
/* 38 */     return this.idMateria;
/*    */   }
/*    */   
/*    */   public void setIdMateria(Integer idMateria) {
/* 42 */     this.idMateria = idMateria;
/*    */   }
/*    */   
/*    */   public String getMateria() {
/* 46 */     return this.materia;
/*    */   }
/*    */   
/*    */   public void setMateria(String materia) {
/* 50 */     this.materia = materia;
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 55 */     int hash = 0;
/* 56 */     hash += (this.idMateria != null) ? this.idMateria.hashCode() : 0;
/* 57 */     return hash;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean equals(Object object) {
/* 63 */     if (!(object instanceof EscMateria)) {
/* 64 */       return false;
/*    */     }
/* 66 */     EscMateria other = (EscMateria)object;
/* 67 */     if ((this.idMateria == null && other.idMateria != null) || (this.idMateria != null && !this.idMateria.equals(other.idMateria))) {
/* 68 */       return false;
/*    */     }
/* 70 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 75 */     return "org.jsuns.escalafon.jpa.EscMateria[ idMateria=" + this.idMateria + " ]";
/*    */   }
/*    */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/EscMateria.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */