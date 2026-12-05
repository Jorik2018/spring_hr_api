/*     */ package gob.regionancash.rh.escalafon.jpa;
/*     */ 
/*     */ import gob.regionancash.rh.jpa.Employee;
/*     */ import java.io.Serializable;
/*     */ import java.util.Date;
/*     */ import javax.persistence.Basic;
/*     */ import javax.persistence.Column;
/*     */ import javax.persistence.Entity;
/*     */ import javax.persistence.Id;
/*     */ import javax.persistence.JoinColumn;
/*     */ import javax.persistence.JoinColumns;
/*     */ import javax.persistence.ManyToOne;
/*     */ import javax.persistence.Table;
/*     */ import javax.persistence.Temporal;
/*     */ import javax.persistence.TemporalType;
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "esc_promociones_doc")
/*     */ public class EscPromocionDoc
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id_prod")
/*     */   private Integer idProd;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "fecha_prom")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechaProm;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id_dtra")
/*     */   private String idDtra;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "estado")
/*     */   private boolean estado;
/*     */   @Column(name = "fecha_fin")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechaFin;
/*     */   @Column(name = "horas")
/*     */   private Short horas;
/*     */   @JoinColumns({@JoinColumn(name = "id_cap", referencedColumnName = "id_cap"), @JoinColumn(name = "id_dep", referencedColumnName = "id_dep")})
/*     */   @ManyToOne(optional = false)
/*     */   private EscCapDocente escCapDocente;
/*     */   @JoinColumn(name = "id_esc", referencedColumnName = "id_esc")
/*     */   @ManyToOne(optional = false)
/*     */   private Employee employee;
/*     */   @JoinColumn(name = "id_tp", referencedColumnName = "id_tp")
/*     */   @ManyToOne(optional = false)
/*     */   private EscTipoPromocion idTp;
/*     */   
/*     */   public EscPromocionDoc() {}
/*     */   
/*     */   public EscPromocionDoc(Integer idProd) {
/*  56 */     this.idProd = idProd;
/*     */   }
/*     */   
/*     */   public EscPromocionDoc(Integer idProd, Date fechaProm, String idDtra, boolean estado) {
/*  60 */     this.idProd = idProd;
/*  61 */     this.fechaProm = fechaProm;
/*  62 */     this.idDtra = idDtra;
/*  63 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public Integer getIdProd() {
/*  67 */     return this.idProd;
/*     */   }
/*     */   
/*     */   public void setIdProd(Integer idProd) {
/*  71 */     this.idProd = idProd;
/*     */   }
/*     */   
/*     */   public Date getFechaProm() {
/*  75 */     return this.fechaProm;
/*     */   }
/*     */   
/*     */   public void setFechaProm(Date fechaProm) {
/*  79 */     this.fechaProm = fechaProm;
/*     */   }
/*     */   
/*     */   public String getIdDtra() {
/*  83 */     return this.idDtra;
/*     */   }
/*     */   
/*     */   public void setIdDtra(String idDtra) {
/*  87 */     this.idDtra = idDtra;
/*     */   }
/*     */   
/*     */   public boolean getEstado() {
/*  91 */     return this.estado;
/*     */   }
/*     */   
/*     */   public void setEstado(boolean estado) {
/*  95 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public Date getFechaFin() {
/*  99 */     return this.fechaFin;
/*     */   }
/*     */   
/*     */   public void setFechaFin(Date fechaFin) {
/* 103 */     this.fechaFin = fechaFin;
/*     */   }
/*     */   
/*     */   public Short getHoras() {
/* 107 */     return this.horas;
/*     */   }
/*     */   
/*     */   public void setHoras(Short horas) {
/* 111 */     this.horas = horas;
/*     */   }
/*     */   
/*     */   public EscCapDocente getEscCapDocente() {
/* 115 */     return this.escCapDocente;
/*     */   }
/*     */   
/*     */   public void setEscCapDocente(EscCapDocente escCapDocente) {
/* 119 */     this.escCapDocente = escCapDocente;
/*     */   }
/*     */   
/*     */   public Employee getEmployee() {
/* 123 */     return this.employee;
/*     */   }
/*     */   
/*     */   public void setEmployee(Employee employee) {
/* 127 */     this.employee = employee;
/*     */   }
/*     */   
/*     */   public EscTipoPromocion getIdTp() {
/* 131 */     return this.idTp;
/*     */   }
/*     */   
/*     */   public void setIdTp(EscTipoPromocion idTp) {
/* 135 */     this.idTp = idTp;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 140 */     int hash = 0;
/* 141 */     hash += (this.idProd != null) ? this.idProd.hashCode() : 0;
/* 142 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 148 */     if (!(object instanceof EscPromocionDoc)) {
/* 149 */       return false;
/*     */     }
/* 151 */     EscPromocionDoc other = (EscPromocionDoc)object;
/* 152 */     if ((this.idProd == null && other.idProd != null) || (this.idProd != null && !this.idProd.equals(other.idProd))) {
/* 153 */       return false;
/*     */     }
/* 155 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 160 */     return "org.jsuns.escalafon.jpa.EscPromocionesDoc[ idProd=" + this.idProd + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/EscPromocionDoc.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */