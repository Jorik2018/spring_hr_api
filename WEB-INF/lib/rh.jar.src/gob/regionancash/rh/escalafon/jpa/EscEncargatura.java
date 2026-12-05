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
/*     */ import org.isobit.directory.jpa.Dependency;
/*     */ 
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "esc_encargaturas")
/*     */ public class EscEncargatura
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id_enc")
/*     */   private Integer idEnc;
/*     */   @Column(name = "fec_inicio")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechaIni;
/*     */   @Column(name = "fec_fin")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechaFin;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "estado")
/*     */   private boolean estado;
/*     */   @Column(name = "id_dtra")
/*     */   private String idDtra;
/*     */   @Column(name = "mencion")
/*     */   private String mencion;
/*     */   @Column(name = "temporada_actual")
/*     */   private Boolean temporadaActual;
/*     */   @JoinColumns({@JoinColumn(name = "id_cap", referencedColumnName = "id_cap"), @JoinColumn(name = "id_dep", referencedColumnName = "id_dep")})
/*     */   @ManyToOne(optional = false)
/*     */   private EscCap escCap;
/*     */   @JoinColumn(name = "id_desp", referencedColumnName = "id_desp")
/*     */   @ManyToOne(optional = false)
/*     */   private EscDesplazamiento idDesp;
/*     */   @JoinColumn(name = "id_esc", referencedColumnName = "id_esc")
/*     */   @ManyToOne(optional = false)
/*     */   private Employee employee;
/*     */   @JoinColumn(name = "id_dep", referencedColumnName = "id_dep", insertable = false, updatable = false)
/*     */   @ManyToOne(optional = false)
/*     */   private Dependency orgDependencia;
/*     */   
/*     */   public Dependency getOrgDependencia() {
/*  59 */     return this.orgDependencia;
/*     */   }
/*     */   
/*     */   public void setOrgDependencia(Dependency orgDependencia) {
/*  63 */     this.orgDependencia = orgDependencia;
/*     */   }
/*     */ 
/*     */   
/*     */   public EscEncargatura() {}
/*     */   
/*     */   public EscEncargatura(Integer idEnc) {
/*  70 */     this.idEnc = idEnc;
/*     */   }
/*     */   
/*     */   public EscEncargatura(Integer idEnc, boolean estado) {
/*  74 */     this.idEnc = idEnc;
/*  75 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public Integer getIdEnc() {
/*  79 */     return this.idEnc;
/*     */   }
/*     */   
/*     */   public void setIdEnc(Integer idEnc) {
/*  83 */     this.idEnc = idEnc;
/*     */   }
/*     */   
/*     */   public Date getFechaIni() {
/*  87 */     return this.fechaIni;
/*     */   }
/*     */   
/*     */   public void setFechaIni(Date fechaIni) {
/*  91 */     this.fechaIni = fechaIni;
/*     */   }
/*     */   
/*     */   public Date getFechaFin() {
/*  95 */     return this.fechaFin;
/*     */   }
/*     */   
/*     */   public void setFechaFin(Date fechaFin) {
/*  99 */     this.fechaFin = fechaFin;
/*     */   }
/*     */   
/*     */   public boolean getEstado() {
/* 103 */     return this.estado;
/*     */   }
/*     */   
/*     */   public void setEstado(boolean estado) {
/* 107 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public String getIdDtra() {
/* 111 */     return this.idDtra;
/*     */   }
/*     */   
/*     */   public void setIdDtra(String idDtra) {
/* 115 */     this.idDtra = idDtra;
/*     */   }
/*     */   
/*     */   public String getMencion() {
/* 119 */     return this.mencion;
/*     */   }
/*     */   
/*     */   public void setMencion(String mencion) {
/* 123 */     this.mencion = mencion;
/*     */   }
/*     */   
/*     */   public Boolean getTemporadaActual() {
/* 127 */     return this.temporadaActual;
/*     */   }
/*     */   
/*     */   public void setTemporadaActual(Boolean temporadaActual) {
/* 131 */     this.temporadaActual = temporadaActual;
/*     */   }
/*     */   
/*     */   public EscCap getEscCap() {
/* 135 */     return this.escCap;
/*     */   }
/*     */   
/*     */   public void setEscCap(EscCap escCap) {
/* 139 */     this.escCap = escCap;
/*     */   }
/*     */   
/*     */   public EscDesplazamiento getIdDesp() {
/* 143 */     return this.idDesp;
/*     */   }
/*     */   
/*     */   public void setIdDesp(EscDesplazamiento idDesp) {
/* 147 */     this.idDesp = idDesp;
/*     */   }
/*     */   
/*     */   public Employee getEmployee() {
/* 151 */     return this.employee;
/*     */   }
/*     */   
/*     */   public void setEmployee(Employee employee) {
/* 155 */     this.employee = employee;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 160 */     int hash = 0;
/* 161 */     hash += (this.idEnc != null) ? this.idEnc.hashCode() : 0;
/* 162 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 168 */     if (!(object instanceof EscEncargatura)) {
/* 169 */       return false;
/*     */     }
/* 171 */     EscEncargatura other = (EscEncargatura)object;
/* 172 */     if ((this.idEnc == null && other.idEnc != null) || (this.idEnc != null && !this.idEnc.equals(other.idEnc))) {
/* 173 */       return false;
/*     */     }
/* 175 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 180 */     return "org.jsuns.escalafon.jpa.EscEncargaturas[ idEnc=" + this.idEnc + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/EscEncargatura.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */