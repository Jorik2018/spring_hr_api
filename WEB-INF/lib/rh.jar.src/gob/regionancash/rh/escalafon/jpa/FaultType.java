/*    */ package gob.regionancash.rh.escalafon.jpa;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ import javax.persistence.Basic;
/*    */ import javax.persistence.Column;
/*    */ import javax.persistence.Entity;
/*    */ import javax.persistence.Id;
/*    */ import javax.persistence.Table;
/*    */ 
/*    */ @Entity
/*    */ @Table(name = "esc_tipo_falta")
/*    */ public class FaultType
/*    */   implements Serializable {
/*    */   private static final long serialVersionUID = 1L;
/*    */   @Id
/*    */   @Basic(optional = false)
/*    */   @Column(name = "id_tf")
/*    */   private Short id;
/*    */   @Basic(optional = false)
/*    */   @Column(name = "falta")
/*    */   private String description;
/*    */   
/*    */   public FaultType() {}
/*    */   
/*    */   public FaultType(Short idTf) {
/* 26 */     this.id = idTf;
/*    */   }
/*    */   
/*    */   public Short getId() {
/* 30 */     return this.id;
/*    */   }
/*    */   
/*    */   public void setId(Short idTf) {
/* 34 */     this.id = idTf;
/*    */   }
/*    */   
/*    */   public String getDescription() {
/* 38 */     return this.description;
/*    */   }
/*    */   
/*    */   public void setDescription(String description) {
/* 42 */     this.description = description;
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 47 */     int hash = 0;
/* 48 */     hash += (this.id != null) ? this.id.hashCode() : 0;
/* 49 */     return hash;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean equals(Object object) {
/* 55 */     if (!(object instanceof FaultType)) {
/* 56 */       return false;
/*    */     }
/* 58 */     FaultType other = (FaultType)object;
/* 59 */     if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
/* 60 */       return false;
/*    */     }
/* 62 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 67 */     return "org.jsuns.escalafon.jpa.EscTipoFalta[ idTf=" + this.id + " ]";
/*    */   }
/*    */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/FaultType.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */