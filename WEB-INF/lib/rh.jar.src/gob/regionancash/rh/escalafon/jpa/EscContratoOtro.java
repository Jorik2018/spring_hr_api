/*     */ package gob.regionancash.rh.escalafon.jpa;
/*     */ 
/*     */ import gob.regionancash.rh.jpa.Employee;
/*     */ import gob.regionancash.rh.jpa.EscTipoPersonal;
/*     */ import java.io.Serializable;
/*     */ import java.math.BigDecimal;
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
/*     */ @Entity
/*     */ @Table(name = "esc_contratos_otros")
/*     */ public class EscContratoOtro
/*     */   implements Serializable
/*     */ {
/*     */   @JoinColumns({@JoinColumn(name = "id_cap", referencedColumnName = "id_cap", insertable = false, updatable = false), @JoinColumn(name = "id_dep", referencedColumnName = "id_dep", insertable = false, updatable = false)})
/*     */   @ManyToOne(optional = false)
/*     */   private EscCap escCap;
/*     */   @JoinColumn(name = "id_esc", referencedColumnName = "id_esc", insertable = false, updatable = false)
/*     */   @ManyToOne(optional = false)
/*     */   private Employee employee;
/*     */   @JoinColumn(name = "id_servicio", referencedColumnName = "id_servicio", insertable = false, updatable = false)
/*     */   @ManyToOne
/*     */   private EscServicio escServicio;
/*     */   @JoinColumn(name = "id_tipo", referencedColumnName = "id_tipo")
/*     */   @ManyToOne(optional = false)
/*     */   private EscTipoPersonal type;
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id_cno")
/*     */   private Integer idCno;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "fec_inicio")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fecInicio;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "fec_fin")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fecFin;
/*     */   @Column(name = "monto")
/*     */   private BigDecimal monto;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "estado")
/*     */   private boolean estado;
/*     */   @Column(name = "id_dtra")
/*     */   private String idDtra;
/*     */   @Column(name = "mencion")
/*     */   private String mencion;
/*     */   @Column(name = "periodo")
/*     */   private String periodo;
/*     */   @Column(name = "adhonoren")
/*     */   private Boolean adhonoren;
/*     */   @Column(name = "id_dep")
/*     */   private Integer idDep;
/*     */   @Column(name = "id_cap")
/*     */   private Integer idCap;
/*     */   @Column(name = "id_esc")
/*     */   private Integer idEsc;
/*     */   @Column(name = "id_servicio")
/*     */   private Integer idServicio;
/*     */   @JoinColumn(name = "id_dep", referencedColumnName = "id_dep", insertable = false, updatable = false)
/*     */   @ManyToOne(optional = false)
/*     */   private Dependency dependency;
/*     */   
/*     */   public Integer getIdServicio() {
/*  77 */     return this.idServicio;
/*     */   }
/*     */   
/*     */   public void setIdServicio(Integer idServicio) {
/*  81 */     this.idServicio = idServicio;
/*     */   }
/*     */   
/*     */   public Integer getIdEsc() {
/*  85 */     return this.idEsc;
/*     */   }
/*     */   
/*     */   public void setIdEsc(Integer idEsc) {
/*  89 */     this.idEsc = idEsc;
/*     */   }
/*     */   
/*     */   public Integer getIdCap() {
/*  93 */     return this.idCap;
/*     */   }
/*     */   
/*     */   public void setIdCap(Integer idCap) {
/*  97 */     this.idCap = idCap;
/*     */   }
/*     */   
/*     */   public Dependency getDependency() {
/* 101 */     return this.dependency;
/*     */   }
/*     */   
/*     */   public void setDependency(Dependency dependencia) {
/* 105 */     this.dependency = dependencia;
/*     */   }
/*     */   
/*     */   public Integer getIdDep() {
/* 109 */     return this.idDep;
/*     */   }
/*     */   
/*     */   public void setIdDep(Integer idDep) {
/* 113 */     this.idDep = idDep;
/*     */   }
/*     */ 
/*     */   
/*     */   public EscContratoOtro() {}
/*     */   
/*     */   public EscContratoOtro(Integer idCno) {
/* 120 */     this.idCno = idCno;
/*     */   }
/*     */   
/*     */   public EscContratoOtro(Integer idCno, Date fecInicio, Date fecFin, boolean estado) {
/* 124 */     this.idCno = idCno;
/* 125 */     this.fecInicio = fecInicio;
/* 126 */     this.fecFin = fecFin;
/* 127 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public Integer getIdCno() {
/* 131 */     return this.idCno;
/*     */   }
/*     */   
/*     */   public void setIdCno(Integer idCno) {
/* 135 */     this.idCno = idCno;
/*     */   }
/*     */   
/*     */   public Date getFecInicio() {
/* 139 */     return this.fecInicio;
/*     */   }
/*     */   
/*     */   public void setFecInicio(Date fecInicio) {
/* 143 */     this.fecInicio = fecInicio;
/*     */   }
/*     */   
/*     */   public Date getFecFin() {
/* 147 */     return this.fecFin;
/*     */   }
/*     */   
/*     */   public void setFecFin(Date fecFin) {
/* 151 */     this.fecFin = fecFin;
/*     */   }
/*     */   
/*     */   public BigDecimal getMonto() {
/* 155 */     return this.monto;
/*     */   }
/*     */   
/*     */   public void setMonto(BigDecimal monto) {
/* 159 */     this.monto = monto;
/*     */   }
/*     */   
/*     */   public boolean getEstado() {
/* 163 */     return this.estado;
/*     */   }
/*     */   
/*     */   public void setEstado(boolean estado) {
/* 167 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public String getIdDtra() {
/* 171 */     return this.idDtra;
/*     */   }
/*     */   
/*     */   public void setIdDtra(String idDtra) {
/* 175 */     this.idDtra = idDtra;
/*     */   }
/*     */   
/*     */   public String getMencion() {
/* 179 */     return this.mencion;
/*     */   }
/*     */   
/*     */   public void setMencion(String mencion) {
/* 183 */     this.mencion = mencion;
/*     */   }
/*     */   
/*     */   public String getPeriodo() {
/* 187 */     return this.periodo;
/*     */   }
/*     */   
/*     */   public void setPeriodo(String periodo) {
/* 191 */     this.periodo = periodo;
/*     */   }
/*     */   
/*     */   public Boolean getAdhonoren() {
/* 195 */     return this.adhonoren;
/*     */   }
/*     */   
/*     */   public void setAdhonoren(Boolean adhonoren) {
/* 199 */     this.adhonoren = adhonoren;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 204 */     int hash = 0;
/* 205 */     hash += (this.idCno != null) ? this.idCno.hashCode() : 0;
/* 206 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 212 */     if (!(object instanceof EscContratoOtro)) {
/* 213 */       return false;
/*     */     }
/* 215 */     EscContratoOtro other = (EscContratoOtro)object;
/* 216 */     if ((this.idCno == null && other.idCno != null) || (this.idCno != null && !this.idCno.equals(other.idCno))) {
/* 217 */       return false;
/*     */     }
/* 219 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 224 */     return "org.jsuns.ocper.trabajador.EscContratosOtros[idCno=" + this.idCno + "]";
/*     */   }
/*     */   
/*     */   public EscCap getEscCap() {
/* 228 */     return this.escCap;
/*     */   }
/*     */   
/*     */   public void setEscCap(EscCap escCap) {
/* 232 */     this.escCap = escCap;
/*     */   }
/*     */   
/*     */   public Employee getEmployee() {
/* 236 */     return this.employee;
/*     */   }
/*     */   
/*     */   public void setEmployee(Employee employee) {
/* 240 */     this.employee = employee;
/*     */   }
/*     */   
/*     */   public EscServicio getEscServicio() {
/* 244 */     return this.escServicio;
/*     */   }
/*     */   
/*     */   public void setEscServicio(EscServicio idServicio) {
/* 248 */     this.escServicio = idServicio;
/*     */   }
/*     */   
/*     */   public EscTipoPersonal getType() {
/* 252 */     return this.type;
/*     */   }
/*     */   
/*     */   public void setType(EscTipoPersonal type) {
/* 256 */     this.type = type;
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/EscContratoOtro.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */