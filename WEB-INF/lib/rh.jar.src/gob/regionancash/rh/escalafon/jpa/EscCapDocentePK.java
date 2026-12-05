/*    */ package gob.regionancash.rh.escalafon.jpa;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ import javax.persistence.Basic;
/*    */ import javax.persistence.Column;
/*    */ import javax.persistence.Embeddable;
/*    */ 
/*    */ @Embeddable
/*    */ public class EscCapDocentePK
/*    */   implements Serializable
/*    */ {
/*    */   @Basic(optional = false)
/*    */   @Column(name = "id_cap")
/*    */   private int idCap;
/*    */   @Basic(optional = false)
/*    */   @Column(name = "id_dep")
/*    */   private int idDep;
/*    */   
/*    */   public EscCapDocentePK() {}
/*    */   
/*    */   public EscCapDocentePK(int idCap, int idDep) {
/* 22 */     this.idCap = idCap;
/* 23 */     this.idDep = idDep;
/*    */   }
/*    */   
/*    */   public int getIdCap() {
/* 27 */     return this.idCap;
/*    */   }
/*    */   
/*    */   public void setIdCap(int idCap) {
/* 31 */     this.idCap = idCap;
/*    */   }
/*    */   
/*    */   public int getIdDep() {
/* 35 */     return this.idDep;
/*    */   }
/*    */   
/*    */   public void setIdDep(int idDep) {
/* 39 */     this.idDep = idDep;
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 44 */     int hash = 0;
/* 45 */     hash += this.idCap;
/* 46 */     hash += this.idDep;
/* 47 */     return hash;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean equals(Object object) {
/* 53 */     if (!(object instanceof EscCapDocentePK)) {
/* 54 */       return false;
/*    */     }
/* 56 */     EscCapDocentePK other = (EscCapDocentePK)object;
/* 57 */     if (this.idCap != other.idCap) {
/* 58 */       return false;
/*    */     }
/* 60 */     if (this.idDep != other.idDep) {
/* 61 */       return false;
/*    */     }
/* 63 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 68 */     return "org.jsuns.escalafon.jpa.EscCapDocentePK[ idCap=" + this.idCap + ", idDep=" + this.idDep + " ]";
/*    */   }
/*    */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/EscCapDocentePK.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */