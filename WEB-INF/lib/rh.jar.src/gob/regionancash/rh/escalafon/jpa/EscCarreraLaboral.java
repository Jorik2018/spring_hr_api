/*     */ package gob.regionancash.rh.escalafon.jpa;
/*     */ 
/*     */ import gob.regionancash.rh.jpa.Employee;
/*     */ import gob.regionancash.rh.jpa.EscTipoPersonal;
/*     */ import java.io.Serializable;
/*     */ import java.math.BigDecimal;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import javax.persistence.Basic;
/*     */ import javax.persistence.CascadeType;
/*     */ import javax.persistence.Column;
/*     */ import javax.persistence.Entity;
/*     */ import javax.persistence.FetchType;
/*     */ import javax.persistence.Id;
/*     */ import javax.persistence.JoinColumn;
/*     */ import javax.persistence.JoinColumns;
/*     */ import javax.persistence.ManyToOne;
/*     */ import javax.persistence.OneToMany;
/*     */ import javax.persistence.Table;
/*     */ import javax.persistence.Temporal;
/*     */ import javax.persistence.TemporalType;
/*     */ import javax.xml.bind.annotation.XmlTransient;
/*     */ import org.isobit.directory.jpa.Dependency;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "esc_carreralaboral")
/*     */ public class EscCarreraLaboral
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id_percl")
/*     */   private Integer idPercl;
/*     */   @Column(name = "id_percl_de")
/*     */   private Integer idPerclDe;
/*     */   @Column(name = "id_cap")
/*     */   private Integer idCap;
/*     */   @Column(name = "tipo_cap")
/*     */   private Boolean tipoCap;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "fecha_ini")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechaIni;
/*     */   @Column(name = "fecha_fin")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechaFin;
/*     */   @Column(name = "cod_dtra")
/*     */   private String codDtra;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "condicion")
/*     */   private short condicion;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "estado")
/*     */   private boolean estado;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "jefe")
/*     */   private boolean jefe;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "plaza")
/*     */   private boolean plaza;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "servicio")
/*     */   private boolean servicio;
/*     */   @Column(name = "horas")
/*     */   private Short horas;
/*     */   @Column(name = "monto")
/*     */   private BigDecimal monto;
/*     */   @Column(name = "mencion")
/*     */   private String mencion;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "migrado")
/*     */   private boolean migrado;
/*     */   @OneToMany(cascade = {CascadeType.ALL}, mappedBy = "escCarreraLaboral")
/*     */   private List<EscLabordependencias> escLabordependenciasList;
/*     */   @JoinColumn(name = "id_desp", referencedColumnName = "id_desp")
/*     */   @ManyToOne(fetch = FetchType.LAZY)
/*     */   private EscDesplazamiento escDesplazamiento;
/*     */   @JoinColumn(name = "id_mov", referencedColumnName = "id_mov")
/*     */   @ManyToOne(optional = false, fetch = FetchType.LAZY)
/*     */   private EscMovimiento escMovimiento;
/*     */   @JoinColumn(name = "id_movmod", referencedColumnName = "id_movmod")
/*     */   @ManyToOne(optional = false, fetch = FetchType.LAZY)
/*     */   private EscMovmodalidad idMovmod;
/*     */   @JoinColumn(name = "id_esc", referencedColumnName = "id_esc")
/*     */   @ManyToOne(optional = false, fetch = FetchType.LAZY)
/*     */   private Employee employee;
/*     */   @JoinColumn(name = "id_servicio", referencedColumnName = "id_servicio")
/*     */   @ManyToOne
/*     */   private EscServicio escServicio;
/*     */   @JoinColumn(name = "id_dep", referencedColumnName = "id_dep")
/*     */   @ManyToOne(fetch = FetchType.LAZY)
/*     */   private Dependency orgDependencia;
/*     */   @JoinColumn(name = "id_tipo", referencedColumnName = "id_tipo")
/*     */   @ManyToOne(optional = false)
/*     */   private EscTipoPersonal escTipoPersonal;
/*     */   @JoinColumn(name = "id_tp", referencedColumnName = "id_tp")
/*     */   @ManyToOne(fetch = FetchType.LAZY)
/*     */   private EscTipoPromocion idTp;
/*     */   @JoinColumns({@JoinColumn(name = "id_cap", referencedColumnName = "id_cap", insertable = false, updatable = false), @JoinColumn(name = "id_dep", referencedColumnName = "id_dep", insertable = false, updatable = false), @JoinColumn(name = "tipo_cap", referencedColumnName = "tipo_cap", insertable = false, updatable = false)})
/*     */   @ManyToOne(optional = true, fetch = FetchType.LAZY)
/*     */   private EscCapUns escCapUns;
/*     */   
/*     */   public EscCapUns getEscCapUns() {
/* 110 */     return this.escCapUns;
/*     */   }
/*     */   
/*     */   public void setEscCapUns(EscCapUns escCapUns) {
/* 114 */     this.escCapUns = escCapUns;
/*     */   }
/*     */   
/*     */   public Dependency getOrgDependencia() {
/* 118 */     return this.orgDependencia;
/*     */   }
/*     */   
/*     */   public void setOrgDependencia(Dependency orgDependencia) {
/* 122 */     this.orgDependencia = orgDependencia;
/*     */   }
/*     */ 
/*     */   
/*     */   public EscCarreraLaboral() {}
/*     */   
/*     */   public EscCarreraLaboral(Integer idPercl) {
/* 129 */     this.idPercl = idPercl;
/*     */   }
/*     */   
/*     */   public EscCarreraLaboral(Integer idPercl, Date fechaIni, short condicion, boolean estado, boolean jefe, boolean plaza, boolean servicio, boolean migrado) {
/* 133 */     this.idPercl = idPercl;
/* 134 */     this.fechaIni = fechaIni;
/* 135 */     this.condicion = condicion;
/* 136 */     this.estado = estado;
/* 137 */     this.jefe = jefe;
/* 138 */     this.plaza = plaza;
/* 139 */     this.servicio = servicio;
/* 140 */     this.migrado = migrado;
/*     */   }
/*     */   
/*     */   public Integer getIdPercl() {
/* 144 */     return this.idPercl;
/*     */   }
/*     */   
/*     */   public void setIdPercl(Integer idPercl) {
/* 148 */     this.idPercl = idPercl;
/*     */   }
/*     */   
/*     */   public Integer getIdPerclDe() {
/* 152 */     return this.idPerclDe;
/*     */   }
/*     */   
/*     */   public EscDesplazamiento getEscDesplazamiento() {
/* 156 */     return this.escDesplazamiento;
/*     */   }
/*     */   
/*     */   public void setEscDesplazamiento(EscDesplazamiento escDesplazamiento) {
/* 160 */     this.escDesplazamiento = escDesplazamiento;
/*     */   }
/*     */   
/*     */   public void setIdPerclDe(Integer idPerclDe) {
/* 164 */     this.idPerclDe = idPerclDe;
/*     */   }
/*     */   
/*     */   public Integer getIdCap() {
/* 168 */     return this.idCap;
/*     */   }
/*     */   
/*     */   public void setIdCap(Integer idCap) {
/* 172 */     this.idCap = idCap;
/*     */   }
/*     */   
/*     */   public Boolean getTipoCap() {
/* 176 */     return this.tipoCap;
/*     */   }
/*     */   
/*     */   public void setTipoCap(Boolean tipoCap) {
/* 180 */     this.tipoCap = tipoCap;
/*     */   }
/*     */   
/*     */   public Date getFechaIni() {
/* 184 */     return this.fechaIni;
/*     */   }
/*     */   
/*     */   public void setFechaIni(Date fechaIni) {
/* 188 */     this.fechaIni = fechaIni;
/*     */   }
/*     */   
/*     */   public Date getFechaFin() {
/* 192 */     return this.fechaFin;
/*     */   }
/*     */   
/*     */   public void setFechaFin(Date fechaFin) {
/* 196 */     this.fechaFin = fechaFin;
/*     */   }
/*     */   
/*     */   public String getCodDtra() {
/* 200 */     return this.codDtra;
/*     */   }
/*     */   
/*     */   public void setCodDtra(String codDtra) {
/* 204 */     this.codDtra = codDtra;
/*     */   }
/*     */   
/*     */   public short getCondicion() {
/* 208 */     return this.condicion;
/*     */   }
/*     */   
/*     */   public void setCondicion(short condicion) {
/* 212 */     this.condicion = condicion;
/*     */   }
/*     */   
/*     */   public boolean getEstado() {
/* 216 */     return this.estado;
/*     */   }
/*     */   
/*     */   public void setEstado(boolean estado) {
/* 220 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public boolean getJefe() {
/* 224 */     return this.jefe;
/*     */   }
/*     */   
/*     */   public void setJefe(boolean jefe) {
/* 228 */     this.jefe = jefe;
/*     */   }
/*     */   
/*     */   public boolean getPlaza() {
/* 232 */     return this.plaza;
/*     */   }
/*     */   
/*     */   public void setPlaza(boolean plaza) {
/* 236 */     this.plaza = plaza;
/*     */   }
/*     */   
/*     */   public boolean getServicio() {
/* 240 */     return this.servicio;
/*     */   }
/*     */   
/*     */   public void setServicio(boolean servicio) {
/* 244 */     this.servicio = servicio;
/*     */   }
/*     */   
/*     */   public Short getHoras() {
/* 248 */     return this.horas;
/*     */   }
/*     */   
/*     */   public void setHoras(Short horas) {
/* 252 */     this.horas = horas;
/*     */   }
/*     */   
/*     */   public BigDecimal getMonto() {
/* 256 */     return this.monto;
/*     */   }
/*     */   
/*     */   public void setMonto(BigDecimal monto) {
/* 260 */     this.monto = monto;
/*     */   }
/*     */   
/*     */   public String getMencion() {
/* 264 */     return this.mencion;
/*     */   }
/*     */   
/*     */   public void setMencion(String mencion) {
/* 268 */     this.mencion = mencion;
/*     */   }
/*     */   
/*     */   public boolean getMigrado() {
/* 272 */     return this.migrado;
/*     */   }
/*     */   
/*     */   public void setMigrado(boolean migrado) {
/* 276 */     this.migrado = migrado;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public List<EscLabordependencias> getEscLabordependenciasList() {
/* 281 */     return this.escLabordependenciasList;
/*     */   }
/*     */   
/*     */   public void setEscLabordependenciasList(List<EscLabordependencias> escLabordependenciasList) {
/* 285 */     this.escLabordependenciasList = escLabordependenciasList;
/*     */   }
/*     */   
/*     */   public EscMovimiento getEscMovimiento() {
/* 289 */     return this.escMovimiento;
/*     */   }
/*     */   
/*     */   public void setEscMovimiento(EscMovimiento escMovimiento) {
/* 293 */     this.escMovimiento = escMovimiento;
/*     */   }
/*     */   
/*     */   public EscTipoPersonal getEscTipoPersonal() {
/* 297 */     return this.escTipoPersonal;
/*     */   }
/*     */   
/*     */   public void setEscTipoPersonal(EscTipoPersonal escTipoPersonal) {
/* 301 */     this.escTipoPersonal = escTipoPersonal;
/*     */   }
/*     */   
/*     */   public EscMovmodalidad getIdMovmod() {
/* 305 */     return this.idMovmod;
/*     */   }
/*     */   
/*     */   public void setIdMovmod(EscMovmodalidad idMovmod) {
/* 309 */     this.idMovmod = idMovmod;
/*     */   }
/*     */   
/*     */   public Employee getEmployee() {
/* 313 */     return this.employee;
/*     */   }
/*     */   
/*     */   public void setEmployee(Employee employee) {
/* 317 */     this.employee = employee;
/*     */   }
/*     */   
/*     */   public EscServicio getEscServicio() {
/* 321 */     return this.escServicio;
/*     */   }
/*     */   
/*     */   public void setEscServicio(EscServicio escServicio) {
/* 325 */     this.escServicio = escServicio;
/*     */   }
/*     */   
/*     */   public EscTipoPersonal getIdTipo() {
/* 329 */     return this.escTipoPersonal;
/*     */   }
/*     */   
/*     */   public void setIdTipo(EscTipoPersonal idTipo) {
/* 333 */     this.escTipoPersonal = idTipo;
/*     */   }
/*     */   
/*     */   public EscTipoPromocion getIdTp() {
/* 337 */     return this.idTp;
/*     */   }
/*     */   
/*     */   public void setIdTp(EscTipoPromocion idTp) {
/* 341 */     this.idTp = idTp;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 346 */     int hash = 0;
/* 347 */     hash += (this.idPercl != null) ? this.idPercl.hashCode() : 0;
/* 348 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 354 */     if (!(object instanceof EscCarreraLaboral)) {
/* 355 */       return false;
/*     */     }
/* 357 */     EscCarreraLaboral other = (EscCarreraLaboral)object;
/* 358 */     if ((this.idPercl == null && other.idPercl != null) || (this.idPercl != null && !this.idPercl.equals(other.idPercl))) {
/* 359 */       return false;
/*     */     }
/* 361 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 366 */     return "org.jsuns.escalafon.jpa.EscCarreraLaboral[ idPercl=" + this.idPercl + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/EscCarreraLaboral.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */