/*     */ package gob.regionancash.rh.escalafon.jpa;
/*     */ 
/*     */ import gob.regionancash.rh.jpa.Employee;
/*     */ import java.io.Serializable;
/*     */ import java.util.Date;
/*     */ import javax.persistence.Basic;
/*     */ import javax.persistence.Column;
/*     */ import javax.persistence.Entity;
/*     */ import javax.persistence.FetchType;
/*     */ import javax.persistence.GeneratedValue;
/*     */ import javax.persistence.GenerationType;
/*     */ import javax.persistence.Id;
/*     */ import javax.persistence.JoinColumn;
/*     */ import javax.persistence.ManyToOne;
/*     */ import javax.persistence.Table;
/*     */ import javax.persistence.TableGenerator;
/*     */ import javax.persistence.Temporal;
/*     */ import javax.persistence.TemporalType;
/*     */ import javax.persistence.Transient;
/*     */ import org.isobit.directory.jpa.Company;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "esc_estudios")
/*     */ public class Study2
/*     */   implements Serializable
/*     */ {
/*     */   @Column(name = "nro_matricula")
/*     */   private Integer nroMatricula;
/*     */   @Column(name = "id_inst")
/*     */   private Integer idInstitucion;
/*     */   @Transient
/*     */   private Company institucion;
/*     */   @JoinColumn(name = "id_nivel", referencedColumnName = "id_nivel")
/*     */   @ManyToOne(optional = false)
/*     */   private EscNivelEstudio nivel;
/*     */   private static final long serialVersionUID = 1L;
/*     */   @JoinColumn(name = "id_esc", referencedColumnName = "id_esc")
/*     */   @ManyToOne(optional = false, fetch = FetchType.LAZY)
/*     */   private Employee employee;
/*     */   @Column(name = "fecha")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fecha;
/*     */   @Column(name = "mension")
/*     */   private String mension;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "materia")
/*     */   private String materia;
/*     */   @Id
/*     */   @Basic(optional = false)
/*     */   @TableGenerator(table = "sequence", pkColumnValue = "id_estud", pkColumnName = "seq_name", valueColumnName = "seq_count", name = "id", allocationSize = 1)
/*     */   @GeneratedValue(strategy = GenerationType.TABLE, generator = "id")
/*     */   private Integer id;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "estado")
/*     */   private boolean estado;
/*     */   @Column(name = "fecha_ini")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechaIni;
/*     */   @Column(name = "fecha_fin")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechaFin;
/*     */   @Column(name = "fecha_aprcu")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechaAprcu;
/*     */   @Column(name = "nro_libro")
/*     */   private Integer nroLibro;
/*     */   @Column(name = "folio")
/*     */   private Integer folio;
/*     */   @Column(name = "nro_orden")
/*     */   private Integer nroOrden;
/*     */   @Column(name = "grado_abrev")
/*     */   private String gradoAbrev;
/*     */   
/*     */   public Study2() {}
/*     */   
/*     */   public Study2(Integer id) {
/*  91 */     this.id = id;
/*     */   }
/*     */   
/*     */   public Employee getEmployee() {
/*  95 */     return this.employee;
/*     */   }
/*     */   
/*     */   public void setEmployee(Employee employee) {
/*  99 */     this.employee = employee;
/*     */   }
/*     */ 
/*     */   
/*     */   public Integer getIdInstitucion() {
/* 104 */     return this.idInstitucion;
/*     */   }
/*     */   
/*     */   public void setIdInstitucion(Integer idInstitucion) {
/* 108 */     this.idInstitucion = idInstitucion;
/*     */   }
/*     */   
/*     */   public Date getFecha() {
/* 112 */     return this.fecha;
/*     */   }
/*     */   
/*     */   public void setFecha(Date fecha) {
/* 116 */     this.fecha = fecha;
/*     */   }
/*     */   
/*     */   public String getMension() {
/* 120 */     return this.mension;
/*     */   }
/*     */   
/*     */   public void setMension(String mension) {
/* 124 */     this.mension = mension;
/*     */   }
/*     */   
/*     */   public String getMateria() {
/* 128 */     return this.materia;
/*     */   }
/*     */   
/*     */   public void setMateria(String materia) {
/* 132 */     this.materia = materia;
/*     */   }
/*     */   
/*     */   public Integer getId() {
/* 136 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(Integer id) {
/* 140 */     this.id = id;
/*     */   }
/*     */   
/*     */   public boolean getEstado() {
/* 144 */     return this.estado;
/*     */   }
/*     */   
/*     */   public void setEstado(boolean estado) {
/* 148 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public Date getFechaIni() {
/* 152 */     return this.fechaIni;
/*     */   }
/*     */   
/*     */   public void setFechaIni(Date fechaIni) {
/* 156 */     this.fechaIni = fechaIni;
/*     */   }
/*     */   
/*     */   public Date getFechaFin() {
/* 160 */     return this.fechaFin;
/*     */   }
/*     */   
/*     */   public void setFechaFin(Date fechaFin) {
/* 164 */     this.fechaFin = fechaFin;
/*     */   }
/*     */   
/*     */   public Date getFechaAprcu() {
/* 168 */     return this.fechaAprcu;
/*     */   }
/*     */   
/*     */   public void setFechaAprcu(Date fechaAprcu) {
/* 172 */     this.fechaAprcu = fechaAprcu;
/*     */   }
/*     */   
/*     */   public Integer getNroLibro() {
/* 176 */     return this.nroLibro;
/*     */   }
/*     */   
/*     */   public void setNroLibro(Integer nroLibro) {
/* 180 */     this.nroLibro = nroLibro;
/*     */   }
/*     */   
/*     */   public Integer getFolio() {
/* 184 */     return this.folio;
/*     */   }
/*     */   
/*     */   public void setFolio(Integer folio) {
/* 188 */     this.folio = folio;
/*     */   }
/*     */   
/*     */   public Integer getNroOrden() {
/* 192 */     return this.nroOrden;
/*     */   }
/*     */   
/*     */   public void setNroOrden(Integer nroOrden) {
/* 196 */     this.nroOrden = nroOrden;
/*     */   }
/*     */   
/*     */   public String getGradoAbrev() {
/* 200 */     return this.gradoAbrev;
/*     */   }
/*     */   
/*     */   public void setGradoAbrev(String gradoAbrev) {
/* 204 */     this.gradoAbrev = gradoAbrev;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 209 */     int hash = 0;
/* 210 */     hash += (this.id != null) ? this.id.hashCode() : 0;
/* 211 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 217 */     if (!(object instanceof Study2)) {
/* 218 */       return false;
/*     */     }
/* 220 */     Study2 other = (Study2)object;
/* 221 */     if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
/* 222 */       return false;
/*     */     }
/* 224 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 229 */     return "org.jsuns.ocper.trabajador.EscEstudios[id=" + this.id + "]";
/*     */   }
/*     */   
/*     */   public Integer getNroMatricula() {
/* 233 */     return this.nroMatricula;
/*     */   }
/*     */   
/*     */   public void setNroMatricula(Integer nroMatricula) {
/* 237 */     this.nroMatricula = nroMatricula;
/*     */   }
/*     */   
/*     */   public Company getInstitucion() {
/* 241 */     return this.institucion;
/*     */   }
/*     */   
/*     */   public void setInstitucion(Company institucion) {
/* 245 */     this.institucion = institucion;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EscNivelEstudio getNivel() {
/* 257 */     return this.nivel;
/*     */   }
/*     */   
/*     */   public void setNivel(EscNivelEstudio nivelEstudios) {
/* 261 */     this.nivel = nivelEstudios;
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/Study2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */