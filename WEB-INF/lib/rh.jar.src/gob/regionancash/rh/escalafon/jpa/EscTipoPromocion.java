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
/*     */ import javax.xml.bind.annotation.XmlTransient;
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "esc_tipo_promocion")
/*     */ public class EscTipoPromocion
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id_tp")
/*     */   private Short idTp;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "tipo_promocion")
/*     */   private String tipoPromocion;
/*     */   @OneToMany(mappedBy = "idTp")
/*     */   private List<EscCarreraLaboral> escCarreraLaboralList;
/*     */   @OneToMany(cascade = {CascadeType.ALL}, mappedBy = "idTp")
/*     */   private List<EscPromocion> escPromocionesList;
/*     */   @OneToMany(cascade = {CascadeType.ALL}, mappedBy = "idTp")
/*     */   private List<EscPromocionDoc> escPromocionesDocList;
/*     */   
/*     */   public EscTipoPromocion() {}
/*     */   
/*     */   public EscTipoPromocion(Short idTp) {
/*  37 */     this.idTp = idTp;
/*     */   }
/*     */   
/*     */   public EscTipoPromocion(Short idTp, String tipoPromocion) {
/*  41 */     this.idTp = idTp;
/*  42 */     this.tipoPromocion = tipoPromocion;
/*     */   }
/*     */   
/*     */   public Short getIdTp() {
/*  46 */     return this.idTp;
/*     */   }
/*     */   
/*     */   public void setIdTp(Short idTp) {
/*  50 */     this.idTp = idTp;
/*     */   }
/*     */   
/*     */   public String getTipoPromocion() {
/*  54 */     return this.tipoPromocion;
/*     */   }
/*     */   
/*     */   public void setTipoPromocion(String tipoPromocion) {
/*  58 */     this.tipoPromocion = tipoPromocion;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public List<EscCarreraLaboral> getEscCarreraLaboralList() {
/*  63 */     return this.escCarreraLaboralList;
/*     */   }
/*     */   
/*     */   public void setEscCarreraLaboralList(List<EscCarreraLaboral> escCarreraLaboralList) {
/*  67 */     this.escCarreraLaboralList = escCarreraLaboralList;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public List<EscPromocion> getEscPromocionesList() {
/*  72 */     return this.escPromocionesList;
/*     */   }
/*     */   
/*     */   public void setEscPromocionesList(List<EscPromocion> escPromocionesList) {
/*  76 */     this.escPromocionesList = escPromocionesList;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public List<EscPromocionDoc> getEscPromocionesDocList() {
/*  81 */     return this.escPromocionesDocList;
/*     */   }
/*     */   
/*     */   public void setEscPromocionesDocList(List<EscPromocionDoc> escPromocionesDocList) {
/*  85 */     this.escPromocionesDocList = escPromocionesDocList;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/*  90 */     int hash = 0;
/*  91 */     hash += (this.idTp != null) ? this.idTp.hashCode() : 0;
/*  92 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/*  98 */     if (!(object instanceof EscTipoPromocion)) {
/*  99 */       return false;
/*     */     }
/* 101 */     EscTipoPromocion other = (EscTipoPromocion)object;
/* 102 */     if ((this.idTp == null && other.idTp != null) || (this.idTp != null && !this.idTp.equals(other.idTp))) {
/* 103 */       return false;
/*     */     }
/* 105 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 110 */     return "org.jsuns.escalafon.jpa.EscTipoPromocion[ idTp=" + this.idTp + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/EscTipoPromocion.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */