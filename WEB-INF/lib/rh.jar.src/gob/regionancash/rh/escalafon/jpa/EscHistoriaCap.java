/*     */ package gob.regionancash.rh.escalafon.jpa;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import javax.persistence.Basic;
/*     */ import javax.persistence.CascadeType;
/*     */ import javax.persistence.Column;
/*     */ import javax.persistence.Entity;
/*     */ import javax.persistence.Id;
/*     */ import javax.persistence.OneToMany;
/*     */ import javax.persistence.Table;
/*     */ import javax.persistence.Temporal;
/*     */ import javax.persistence.TemporalType;
/*     */ import javax.xml.bind.annotation.XmlRootElement;
/*     */ import javax.xml.bind.annotation.XmlTransient;
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "esc_historia_cap")
/*     */ @XmlRootElement
/*     */ public class EscHistoriaCap
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id_hist_cap")
/*     */   private Integer idHistCap;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id_dtra")
/*     */   private String idDtra;
/*     */   @Column(name = "elaborada")
/*     */   private String elaborada;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "estado")
/*     */   private boolean estado;
/*     */   @Column(name = "fecha_doc")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechaDoc;
/*     */   @OneToMany(mappedBy = "idHistCap")
/*     */   private List<EscCap> escCapList;
/*     */   @OneToMany(cascade = {CascadeType.ALL}, mappedBy = "idHistCap")
/*     */   private List<EscCapDocente> escCapDocenteList;
/*     */   @OneToMany(mappedBy = "idHistCap")
/*     */   private List<EscCapUns> escCapUnsList;
/*     */   
/*     */   public EscHistoriaCap() {}
/*     */   
/*     */   public EscHistoriaCap(Integer idHistCap) {
/*  50 */     this.idHistCap = idHistCap;
/*     */   }
/*     */   
/*     */   public EscHistoriaCap(Integer idHistCap, String idDtra, boolean estado) {
/*  54 */     this.idHistCap = idHistCap;
/*  55 */     this.idDtra = idDtra;
/*  56 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public Integer getIdHistCap() {
/*  60 */     return this.idHistCap;
/*     */   }
/*     */   
/*     */   public void setIdHistCap(Integer idHistCap) {
/*  64 */     this.idHistCap = idHistCap;
/*     */   }
/*     */   
/*     */   public String getIdDtra() {
/*  68 */     return this.idDtra;
/*     */   }
/*     */   
/*     */   public void setIdDtra(String idDtra) {
/*  72 */     this.idDtra = idDtra;
/*     */   }
/*     */   
/*     */   public String getElaborada() {
/*  76 */     return this.elaborada;
/*     */   }
/*     */   
/*     */   public void setElaborada(String elaborada) {
/*  80 */     this.elaborada = elaborada;
/*     */   }
/*     */   
/*     */   public boolean getEstado() {
/*  84 */     return this.estado;
/*     */   }
/*     */   
/*     */   public void setEstado(boolean estado) {
/*  88 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public Date getFechaDoc() {
/*  92 */     return this.fechaDoc;
/*     */   }
/*     */   
/*     */   public void setFechaDoc(Date fechaDoc) {
/*  96 */     this.fechaDoc = fechaDoc;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public List<EscCap> getEscCapList() {
/* 101 */     return this.escCapList;
/*     */   }
/*     */   
/*     */   public void setEscCapList(List<EscCap> escCapList) {
/* 105 */     this.escCapList = escCapList;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public List<EscCapDocente> getEscCapDocenteList() {
/* 110 */     return this.escCapDocenteList;
/*     */   }
/*     */   
/*     */   public void setEscCapDocenteList(List<EscCapDocente> escCapDocenteList) {
/* 114 */     this.escCapDocenteList = escCapDocenteList;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public List<EscCapUns> getEscCapUnsList() {
/* 119 */     return this.escCapUnsList;
/*     */   }
/*     */   
/*     */   public void setEscCapUnsList(List<EscCapUns> escCapUnsList) {
/* 123 */     this.escCapUnsList = escCapUnsList;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 128 */     int hash = 0;
/* 129 */     hash += (this.idHistCap != null) ? this.idHistCap.hashCode() : 0;
/* 130 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 136 */     if (!(object instanceof EscHistoriaCap)) {
/* 137 */       return false;
/*     */     }
/* 139 */     EscHistoriaCap other = (EscHistoriaCap)object;
/* 140 */     if ((this.idHistCap == null && other.idHistCap != null) || (this.idHistCap != null && !this.idHistCap.equals(other.idHistCap))) {
/* 141 */       return false;
/*     */     }
/* 143 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 148 */     return "org.jsuns.escalafon.jpa.EscHistoriaCap[ idHistCap=" + this.idHistCap + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/EscHistoriaCap.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */