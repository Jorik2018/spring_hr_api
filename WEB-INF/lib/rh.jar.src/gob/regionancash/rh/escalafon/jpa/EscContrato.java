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
/*     */ @Table(name = "esc_contratos")
/*     */ public class EscContrato
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id_dtra")
/*     */   private String idDtra;
/*     */   @Column(name = "mencion")
/*     */   private String mencion;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "fecha_ini")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechaIni;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "fecha_fin")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechaFin;
/*     */   @Id
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id_cn")
/*     */   private Integer idCn;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "estado")
/*     */   private boolean estado;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "jefe")
/*     */   private boolean jefe;
/*     */   @Column(name = "plaza")
/*     */   private Boolean plaza;
/*     */   @JoinColumns({@JoinColumn(name = "id_cap", referencedColumnName = "id_cap"), @JoinColumn(name = "id_dep", referencedColumnName = "id_dep")})
/*     */   @ManyToOne(optional = false)
/*     */   private EscCap escCap;
/*     */   @JoinColumn(name = "id_esc", referencedColumnName = "id_esc")
/*     */   @ManyToOne(optional = false)
/*     */   private Employee employee;
/*     */   
/*     */   public EscContrato() {}
/*     */   
/*     */   public EscContrato(Integer idCn) {
/*  60 */     this.idCn = idCn;
/*     */   }
/*     */   
/*     */   public EscContrato(Integer idCn, String idDtra, Date fechaIni, Date fechaFin, boolean estado, boolean jefe) {
/*  64 */     this.idCn = idCn;
/*  65 */     this.idDtra = idDtra;
/*  66 */     this.fechaIni = fechaIni;
/*  67 */     this.fechaFin = fechaFin;
/*  68 */     this.estado = estado;
/*  69 */     this.jefe = jefe;
/*     */   }
/*     */   
/*     */   public String getIdDtra() {
/*  73 */     return this.idDtra;
/*     */   }
/*     */   
/*     */   public void setIdDtra(String idDtra) {
/*  77 */     this.idDtra = idDtra;
/*     */   }
/*     */   
/*     */   public String getMencion() {
/*  81 */     return this.mencion;
/*     */   }
/*     */   
/*     */   public void setMencion(String mencion) {
/*  85 */     this.mencion = mencion;
/*     */   }
/*     */   
/*     */   public Date getFechaIni() {
/*  89 */     return this.fechaIni;
/*     */   }
/*     */   
/*     */   public void setFechaIni(Date fechaIni) {
/*  93 */     this.fechaIni = fechaIni;
/*     */   }
/*     */   
/*     */   public Date getFechaFin() {
/*  97 */     return this.fechaFin;
/*     */   }
/*     */   
/*     */   public void setFechaFin(Date fechaFin) {
/* 101 */     this.fechaFin = fechaFin;
/*     */   }
/*     */   
/*     */   public Integer getIdCn() {
/* 105 */     return this.idCn;
/*     */   }
/*     */   
/*     */   public void setIdCn(Integer idCn) {
/* 109 */     this.idCn = idCn;
/*     */   }
/*     */   
/*     */   public boolean getEstado() {
/* 113 */     return this.estado;
/*     */   }
/*     */   
/*     */   public void setEstado(boolean estado) {
/* 117 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public boolean getJefe() {
/* 121 */     return this.jefe;
/*     */   }
/*     */   
/*     */   public void setJefe(boolean jefe) {
/* 125 */     this.jefe = jefe;
/*     */   }
/*     */   
/*     */   public Boolean getPlaza() {
/* 129 */     return this.plaza;
/*     */   }
/*     */   
/*     */   public void setPlaza(Boolean plaza) {
/* 133 */     this.plaza = plaza;
/*     */   }
/*     */   
/*     */   public EscCap getEscCap() {
/* 137 */     return this.escCap;
/*     */   }
/*     */   
/*     */   public void setEscCap(EscCap escCap) {
/* 141 */     this.escCap = escCap;
/*     */   }
/*     */   
/*     */   public Employee getEmployee() {
/* 145 */     return this.employee;
/*     */   }
/*     */   
/*     */   public void setEmployee(Employee employee) {
/* 149 */     this.employee = employee;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 154 */     int hash = 0;
/* 155 */     hash += (this.idCn != null) ? this.idCn.hashCode() : 0;
/* 156 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 162 */     if (!(object instanceof EscContrato)) {
/* 163 */       return false;
/*     */     }
/* 165 */     EscContrato other = (EscContrato)object;
/* 166 */     if ((this.idCn == null && other.idCn != null) || (this.idCn != null && !this.idCn.equals(other.idCn))) {
/* 167 */       return false;
/*     */     }
/* 169 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 174 */     return "org.jsuns.escalafon.jpa.EscContratos[ idCn=" + this.idCn + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/EscContrato.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */