/*    */ package gob.regionancash.rh.escalafon.jpa;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ import javax.persistence.Basic;
/*    */ import javax.persistence.Column;
/*    */ import javax.persistence.Entity;
/*    */ import javax.persistence.Id;
/*    */ import javax.persistence.Table;
/*    */ 
/*    */ 
/*    */ @Entity
/*    */ @Table(name = "esc_condicion_cap")
/*    */ public class EscCondicionCap
/*    */   implements Serializable
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   @Id
/*    */   @Basic(optional = false)
/*    */   @Column(name = "id_cc")
/*    */   private Short id;
/*    */   @Basic(optional = false)
/*    */   @Column(name = "condicion")
/*    */   private String name;
/*    */   
/*    */   public EscCondicionCap() {}
/*    */   
/*    */   public EscCondicionCap(Short idCc) {
/* 28 */     this.id = idCc;
/*    */   }
/*    */   
/*    */   public EscCondicionCap(Short idCc, String condicion) {
/* 32 */     this.id = idCc;
/* 33 */     this.name = condicion;
/*    */   }
/*    */   
/*    */   public Short getId() {
/* 37 */     return this.id;
/*    */   }
/*    */   
/*    */   public void setId(Short id) {
/* 41 */     this.id = id;
/*    */   }
/*    */   
/*    */   public String getName() {
/* 45 */     return this.name;
/*    */   }
/*    */   
/*    */   public void setName(String name) {
/* 49 */     this.name = name;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 56 */     int hash = 0;
/* 57 */     hash += (this.id != null) ? this.id.hashCode() : 0;
/* 58 */     return hash;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean equals(Object object) {
/* 64 */     if (!(object instanceof EscCondicionCap)) {
/* 65 */       return false;
/*    */     }
/* 67 */     EscCondicionCap other = (EscCondicionCap)object;
/* 68 */     if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
/* 69 */       return false;
/*    */     }
/* 71 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 76 */     return this.id + ": " + this.name;
/*    */   }
/*    */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/EscCondicionCap.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */