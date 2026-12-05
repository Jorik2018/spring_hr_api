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
/*     */ @Table(name = "esc_rotaciones_cas")
/*     */ public class EscRotacionCas
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id_rot")
/*     */   private Integer idRot;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "fec_inicio")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fecInicio;
/*     */   @Column(name = "fec_fin")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fecFin;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "estado")
/*     */   private boolean estado;
/*     */   @Column(name = "id_dtra")
/*     */   private String idDtra;
/*     */   @Column(name = "mencion")
/*     */   private String mencion;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "jefe")
/*     */   private boolean jefe;
/*     */   @JoinColumns({@JoinColumn(name = "id_cap", referencedColumnName = "id_cap"), @JoinColumn(name = "id_dep", referencedColumnName = "id_dep")})
/*     */   @ManyToOne(optional = false)
/*     */   private EscCap escCap;
/*     */   @JoinColumn(name = "id_desp", referencedColumnName = "id_desp")
/*     */   @ManyToOne(optional = false)
/*     */   private EscDesplazamiento idDesp;
/*     */   @JoinColumn(name = "id_esc", referencedColumnName = "id_esc")
/*     */   @ManyToOne(optional = false)
/*     */   private Employee employee;
/*     */   
/*     */   public EscRotacionCas() {}
/*     */   
/*     */   public EscRotacionCas(Integer idRot) {
/*  59 */     this.idRot = idRot;
/*     */   }
/*     */   
/*     */   public EscRotacionCas(Integer idRot, Date fecInicio, boolean estado, boolean jefe) {
/*  63 */     this.idRot = idRot;
/*  64 */     this.fecInicio = fecInicio;
/*  65 */     this.estado = estado;
/*  66 */     this.jefe = jefe;
/*     */   }
/*     */   
/*     */   public Integer getIdRot() {
/*  70 */     return this.idRot;
/*     */   }
/*     */   
/*     */   public void setIdRot(Integer idRot) {
/*  74 */     this.idRot = idRot;
/*     */   }
/*     */   
/*     */   public Date getFecInicio() {
/*  78 */     return this.fecInicio;
/*     */   }
/*     */   
/*     */   public void setFecInicio(Date fecInicio) {
/*  82 */     this.fecInicio = fecInicio;
/*     */   }
/*     */   
/*     */   public Date getFecFin() {
/*  86 */     return this.fecFin;
/*     */   }
/*     */   
/*     */   public void setFecFin(Date fecFin) {
/*  90 */     this.fecFin = fecFin;
/*     */   }
/*     */   
/*     */   public boolean getEstado() {
/*  94 */     return this.estado;
/*     */   }
/*     */   
/*     */   public void setEstado(boolean estado) {
/*  98 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public String getIdDtra() {
/* 102 */     return this.idDtra;
/*     */   }
/*     */   
/*     */   public void setIdDtra(String idDtra) {
/* 106 */     this.idDtra = idDtra;
/*     */   }
/*     */   
/*     */   public String getMencion() {
/* 110 */     return this.mencion;
/*     */   }
/*     */   
/*     */   public void setMencion(String mencion) {
/* 114 */     this.mencion = mencion;
/*     */   }
/*     */   
/*     */   public boolean getJefe() {
/* 118 */     return this.jefe;
/*     */   }
/*     */   
/*     */   public void setJefe(boolean jefe) {
/* 122 */     this.jefe = jefe;
/*     */   }
/*     */   
/*     */   public EscCap getEscCap() {
/* 126 */     return this.escCap;
/*     */   }
/*     */   
/*     */   public void setEscCap(EscCap escCap) {
/* 130 */     this.escCap = escCap;
/*     */   }
/*     */   
/*     */   public EscDesplazamiento getIdDesp() {
/* 134 */     return this.idDesp;
/*     */   }
/*     */   
/*     */   public void setIdDesp(EscDesplazamiento idDesp) {
/* 138 */     this.idDesp = idDesp;
/*     */   }
/*     */   
/*     */   public Employee getEmployee() {
/* 142 */     return this.employee;
/*     */   }
/*     */   
/*     */   public void setEmployee(Employee employee) {
/* 146 */     this.employee = employee;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 151 */     int hash = 0;
/* 152 */     hash += (this.idRot != null) ? this.idRot.hashCode() : 0;
/* 153 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 159 */     if (!(object instanceof EscRotacionCas)) {
/* 160 */       return false;
/*     */     }
/* 162 */     EscRotacionCas other = (EscRotacionCas)object;
/* 163 */     if ((this.idRot == null && other.idRot != null) || (this.idRot != null && !this.idRot.equals(other.idRot))) {
/* 164 */       return false;
/*     */     }
/* 166 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 171 */     return "org.jsuns.escalafon.jpa.EscRotacionesCas[ idRot=" + this.idRot + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/EscRotacionCas.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */