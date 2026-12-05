/*    */ package gob.regionancash.rh.escalafon.jpa;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ import javax.persistence.Basic;
/*    */ import javax.persistence.Column;
/*    */ import javax.persistence.Embeddable;
/*    */ 
/*    */ @Embeddable
/*    */ public class EscCapUnsPK
/*    */   implements Serializable
/*    */ {
/*    */   @Basic(optional = false)
/*    */   @Column(name = "id_cap")
/*    */   private int idCap;
/*    */   @Basic(optional = false)
/*    */   @Column(name = "id_dep")
/*    */   private int idDep;
/*    */   @Basic(optional = false)
/*    */   @Column(name = "tipo_cap")
/*    */   private boolean tipoCap;
/*    */   
/*    */   public EscCapUnsPK() {}
/*    */   
/*    */   public EscCapUnsPK(int idCap, int idDep, boolean tipoCap) {
/* 25 */     this.idCap = idCap;
/* 26 */     this.idDep = idDep;
/* 27 */     this.tipoCap = tipoCap;
/*    */   }
/*    */   
/*    */   public int getIdCap() {
/* 31 */     return this.idCap;
/*    */   }
/*    */   
/*    */   public void setIdCap(int idCap) {
/* 35 */     this.idCap = idCap;
/*    */   }
/*    */   
/*    */   public int getIdDep() {
/* 39 */     return this.idDep;
/*    */   }
/*    */   
/*    */   public void setIdDep(int idDep) {
/* 43 */     this.idDep = idDep;
/*    */   }
/*    */   
/*    */   public boolean getTipoCap() {
/* 47 */     return this.tipoCap;
/*    */   }
/*    */   
/*    */   public void setTipoCap(boolean tipoCap) {
/* 51 */     this.tipoCap = tipoCap;
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 56 */     int hash = 0;
/* 57 */     hash += this.idCap;
/* 58 */     hash += this.idDep;
/* 59 */     hash += this.tipoCap ? 1 : 0;
/* 60 */     return hash;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean equals(Object object) {
/* 66 */     if (!(object instanceof EscCapUnsPK)) {
/* 67 */       return false;
/*    */     }
/* 69 */     EscCapUnsPK other = (EscCapUnsPK)object;
/* 70 */     if (this.idCap != other.idCap) {
/* 71 */       return false;
/*    */     }
/* 73 */     if (this.idDep != other.idDep) {
/* 74 */       return false;
/*    */     }
/* 76 */     if (this.tipoCap != other.tipoCap) {
/* 77 */       return false;
/*    */     }
/* 79 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 84 */     return "org.jsuns.escalafon.jpa.EscCapUnsPK[ idCap=" + this.idCap + ", idDep=" + this.idDep + ", tipoCap=" + this.tipoCap + " ]";
/*    */   }
/*    */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/EscCapUnsPK.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */