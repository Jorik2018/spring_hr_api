/*     */ package gob.regionancash.rh.escalafon.jpa;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.List;
/*     */ import javax.persistence.Basic;
/*     */ import javax.persistence.CascadeType;
/*     */ import javax.persistence.Column;
/*     */ import javax.persistence.Entity;
/*     */ import javax.persistence.Id;
/*     */ import javax.persistence.OneToMany;
/*     */ import javax.persistence.Table;
/*     */ import javax.xml.bind.annotation.XmlRootElement;
/*     */ import javax.xml.bind.annotation.XmlTransient;
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "esc_movimientos")
/*     */ @XmlRootElement
/*     */ public class EscMovimiento
/*     */   implements Serializable {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id_mov")
/*     */   private Short idMov;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "movimiento")
/*     */   private String movimiento;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "abrev")
/*     */   private String abrev;
/*     */   @OneToMany(cascade = {CascadeType.ALL}, mappedBy = "escMovimiento")
/*     */   private List<EscCarreraLaboral> escCarreraLaboralList;
/*     */   
/*     */   public EscMovimiento() {}
/*     */   
/*     */   public EscMovimiento(Short idMov) {
/*  37 */     this.idMov = idMov;
/*     */   }
/*     */   
/*     */   public EscMovimiento(Short idMov, String movimiento, String abrev) {
/*  41 */     this.idMov = idMov;
/*  42 */     this.movimiento = movimiento;
/*  43 */     this.abrev = abrev;
/*     */   }
/*     */   
/*     */   public Short getIdMov() {
/*  47 */     return this.idMov;
/*     */   }
/*     */   
/*     */   public void setIdMov(Short idMov) {
/*  51 */     this.idMov = idMov;
/*     */   }
/*     */   
/*     */   public String getMovimiento() {
/*  55 */     return this.movimiento;
/*     */   }
/*     */   
/*     */   public void setMovimiento(String movimiento) {
/*  59 */     this.movimiento = movimiento;
/*     */   }
/*     */   
/*     */   public String getAbrev() {
/*  63 */     return this.abrev;
/*     */   }
/*     */   
/*     */   public void setAbrev(String abrev) {
/*  67 */     this.abrev = abrev;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public List<EscCarreraLaboral> getEscCarreraLaboralList() {
/*  72 */     return this.escCarreraLaboralList;
/*     */   }
/*     */   
/*     */   public void setEscCarreraLaboralList(List<EscCarreraLaboral> escCarreraLaboralList) {
/*  76 */     this.escCarreraLaboralList = escCarreraLaboralList;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/*  81 */     int hash = 0;
/*  82 */     hash += (this.idMov != null) ? this.idMov.hashCode() : 0;
/*  83 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/*  89 */     if (!(object instanceof EscMovimiento)) {
/*  90 */       return false;
/*     */     }
/*  92 */     EscMovimiento other = (EscMovimiento)object;
/*  93 */     if ((this.idMov == null && other.idMov != null) || (this.idMov != null && !this.idMov.equals(other.idMov))) {
/*  94 */       return false;
/*     */     }
/*  96 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 101 */     return "org.jsuns.escalafon.jpa.EscMovimientos[ idMov=" + this.idMov + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/EscMovimiento.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */