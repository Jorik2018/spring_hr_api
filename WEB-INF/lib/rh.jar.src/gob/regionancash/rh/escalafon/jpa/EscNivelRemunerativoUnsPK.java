/*    */ package gob.regionancash.rh.escalafon.jpa;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ import javax.persistence.Basic;
/*    */ import javax.persistence.Column;
/*    */ import javax.persistence.Embeddable;
/*    */ 
/*    */ @Embeddable
/*    */ public class EscNivelRemunerativoUnsPK
/*    */   implements Serializable
/*    */ {
/*    */   @Basic(optional = false)
/*    */   @Column(name = "id_nivel")
/*    */   private short idNivel;
/*    */   @Basic(optional = false)
/*    */   @Column(name = "tipo")
/*    */   private boolean tipo;
/*    */   
/*    */   public EscNivelRemunerativoUnsPK() {}
/*    */   
/*    */   public EscNivelRemunerativoUnsPK(short idNivel, boolean tipo) {
/* 22 */     this.idNivel = idNivel;
/* 23 */     this.tipo = tipo;
/*    */   }
/*    */   
/*    */   public short getIdNivel() {
/* 27 */     return this.idNivel;
/*    */   }
/*    */   
/*    */   public void setIdNivel(short idNivel) {
/* 31 */     this.idNivel = idNivel;
/*    */   }
/*    */   
/*    */   public boolean getTipo() {
/* 35 */     return this.tipo;
/*    */   }
/*    */   
/*    */   public void setTipo(boolean tipo) {
/* 39 */     this.tipo = tipo;
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 44 */     int hash = 0;
/* 45 */     hash += this.idNivel;
/* 46 */     hash += this.tipo ? 1 : 0;
/* 47 */     return hash;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean equals(Object object) {
/* 53 */     if (!(object instanceof EscNivelRemunerativoUnsPK)) {
/* 54 */       return false;
/*    */     }
/* 56 */     EscNivelRemunerativoUnsPK other = (EscNivelRemunerativoUnsPK)object;
/* 57 */     if (this.idNivel != other.idNivel) {
/* 58 */       return false;
/*    */     }
/* 60 */     if (this.tipo != other.tipo) {
/* 61 */       return false;
/*    */     }
/* 63 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 68 */     return "org.jsuns.escalafon.jpa.EscNivelRemunerativoUnsPK[ idNivel=" + this.idNivel + ", tipo=" + this.tipo + " ]";
/*    */   }
/*    */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/EscNivelRemunerativoUnsPK.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */