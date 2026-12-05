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
/*    */ 
/*    */ 
/*    */ @Entity
/*    */ @Table(name = "esc_tipo_cap")
/*    */ public class EscTipoCap
/*    */   implements Serializable
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   @Id
/*    */   @Basic(optional = false)
/*    */   @Column(name = "id_tc")
/*    */   private Short id;
/*    */   @Basic(optional = false)
/*    */   @Column(name = "tipos")
/*    */   private String name;
/*    */   
/*    */   public EscTipoCap() {}
/*    */   
/*    */   public EscTipoCap(Short idTc) {
/* 30 */     this.id = idTc;
/*    */   }
/*    */   
/*    */   public EscTipoCap(Short idTc, String tipos) {
/* 34 */     this.id = idTc;
/* 35 */     this.name = tipos;
/*    */   }
/*    */   
/*    */   public Short getId() {
/* 39 */     return this.id;
/*    */   }
/*    */   
/*    */   public void setId(Short id) {
/* 43 */     this.id = id;
/*    */   }
/*    */   
/*    */   public String getName() {
/* 47 */     return this.name;
/*    */   }
/*    */   
/*    */   public void setName(String name) {
/* 51 */     this.name = name;
/*    */   }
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
/* 64 */     if (!(object instanceof EscTipoCap)) {
/* 65 */       return false;
/*    */     }
/* 67 */     EscTipoCap other = (EscTipoCap)object;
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


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/EscTipoCap.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */