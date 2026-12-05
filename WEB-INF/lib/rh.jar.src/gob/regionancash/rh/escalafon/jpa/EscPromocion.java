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
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "esc_promociones")
/*     */ public class EscPromocion
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id_pro")
/*     */   private Integer idPro;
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
/*     */   @JoinColumns({@JoinColumn(name = "id_cap", referencedColumnName = "id_cap"), @JoinColumn(name = "id_dep", referencedColumnName = "id_dep")})
/*     */   @ManyToOne(optional = false)
/*     */   private EscCap escCap;
/*     */   @JoinColumn(name = "id_esc", referencedColumnName = "id_esc")
/*     */   @ManyToOne(optional = false)
/*     */   private Employee employee;
/*     */   @JoinColumn(name = "id_tp", referencedColumnName = "id_tp")
/*     */   @ManyToOne(optional = false)
/*     */   private EscTipoPromocion idTp;
/*     */   
/*     */   public EscPromocion() {}
/*     */   
/*     */   public EscPromocion(Integer idPro) {
/*  55 */     this.idPro = idPro;
/*     */   }
/*     */   
/*     */   public EscPromocion(Integer idPro, Date fechaProm, String idDtra, boolean estado) {
/*  59 */     this.idPro = idPro;
/*  60 */     this.fechaProm = fechaProm;
/*  61 */     this.idDtra = idDtra;
/*  62 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public Integer getIdPro() {
/*  66 */     return this.idPro;
/*     */   }
/*     */   
/*     */   public void setIdPro(Integer idPro) {
/*  70 */     this.idPro = idPro;
/*     */   }
/*     */   
/*     */   public Date getFechaProm() {
/*  74 */     return this.fechaProm;
/*     */   }
/*     */   
/*     */   public void setFechaProm(Date fechaProm) {
/*  78 */     this.fechaProm = fechaProm;
/*     */   }
/*     */   
/*     */   public String getIdDtra() {
/*  82 */     return this.idDtra;
/*     */   }
/*     */   
/*     */   public void setIdDtra(String idDtra) {
/*  86 */     this.idDtra = idDtra;
/*     */   }
/*     */   
/*     */   public boolean getEstado() {
/*  90 */     return this.estado;
/*     */   }
/*     */   
/*     */   public void setEstado(boolean estado) {
/*  94 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public Date getFechaFin() {
/*  98 */     return this.fechaFin;
/*     */   }
/*     */   
/*     */   public void setFechaFin(Date fechaFin) {
/* 102 */     this.fechaFin = fechaFin;
/*     */   }
/*     */   
/*     */   public EscCap getEscCap() {
/* 106 */     return this.escCap;
/*     */   }
/*     */   
/*     */   public void setEscCap(EscCap escCap) {
/* 110 */     this.escCap = escCap;
/*     */   }
/*     */   
/*     */   public Employee getEmployee() {
/* 114 */     return this.employee;
/*     */   }
/*     */   
/*     */   public void setEmployee(Employee employee) {
/* 118 */     this.employee = employee;
/*     */   }
/*     */   
/*     */   public EscTipoPromocion getIdTp() {
/* 122 */     return this.idTp;
/*     */   }
/*     */   
/*     */   public void setIdTp(EscTipoPromocion idTp) {
/* 126 */     this.idTp = idTp;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 131 */     int hash = 0;
/* 132 */     hash += (this.idPro != null) ? this.idPro.hashCode() : 0;
/* 133 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 139 */     if (!(object instanceof EscPromocion)) {
/* 140 */       return false;
/*     */     }
/* 142 */     EscPromocion other = (EscPromocion)object;
/* 143 */     if ((this.idPro == null && other.idPro != null) || (this.idPro != null && !this.idPro.equals(other.idPro))) {
/* 144 */       return false;
/*     */     }
/* 146 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 151 */     return "org.jsuns.escalafon.jpa.EscPromociones[ idPro=" + this.idPro + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/EscPromocion.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */