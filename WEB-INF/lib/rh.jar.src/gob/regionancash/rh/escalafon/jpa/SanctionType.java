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
/*    */ @Table(name = "esc_tipo_sancion")
/*    */ public class SanctionType
/*    */   implements Serializable
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   @Id
/*    */   @Basic(optional = false)
/*    */   @Column(name = "id_ts")
/*    */   private Integer id;
/*    */   @Basic(optional = false)
/*    */   @Column(name = "sancion")
/*    */   private String name;
/*    */   
/*    */   public Integer getId() {
/* 26 */     return this.id;
/*    */   }
/*    */   
/*    */   public void setId(Integer id) {
/* 30 */     this.id = id;
/*    */   }
/*    */   
/*    */   public String getName() {
/* 34 */     return this.name;
/*    */   }
/*    */   
/*    */   public void setName(String name) {
/* 38 */     this.name = name;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 45 */     int hash = 0;
/* 46 */     hash += (this.id != null) ? this.id.hashCode() : 0;
/* 47 */     return hash;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean equals(Object object) {
/* 53 */     if (!(object instanceof SanctionType)) {
/* 54 */       return false;
/*    */     }
/* 56 */     SanctionType other = (SanctionType)object;
/* 57 */     if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
/* 58 */       return false;
/*    */     }
/* 60 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 65 */     return "org.jsuns.escalafon.jpa.EscTipoSancion[ id=" + this.id + " ]";
/*    */   }
/*    */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/SanctionType.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */