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
/*     */ @Table(name = "esc_rotaciones")
/*     */ public class EscRotacion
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
/*     */   public EscRotacion() {}
/*     */   
/*     */   public EscRotacion(Integer idRot) {
/*  59 */     this.idRot = idRot;
/*     */   }
/*     */   
/*     */   public Employee getEmployee() {
/*  63 */     return this.employee;
/*     */   }
/*     */   
/*     */   public void setEmployee(Employee employee) {
/*  67 */     this.employee = employee;
/*     */   }
/*     */   
/*     */   public Integer getIdRot() {
/*  71 */     return this.idRot;
/*     */   }
/*     */   
/*     */   public void setIdRot(Integer idRot) {
/*  75 */     this.idRot = idRot;
/*     */   }
/*     */   
/*     */   public boolean getEstado() {
/*  79 */     return this.estado;
/*     */   }
/*     */   
/*     */   public void setEstado(boolean estado) {
/*  83 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public String getIdDtra() {
/*  87 */     return this.idDtra;
/*     */   }
/*     */   
/*     */   public void setIdDtra(String idDtra) {
/*  91 */     this.idDtra = idDtra;
/*     */   }
/*     */   
/*     */   public String getMencion() {
/*  95 */     return this.mencion;
/*     */   }
/*     */   
/*     */   public void setMencion(String mencion) {
/*  99 */     this.mencion = mencion;
/*     */   }
/*     */   
/*     */   public boolean getJefe() {
/* 103 */     return this.jefe;
/*     */   }
/*     */   
/*     */   public void setJefe(boolean jefe) {
/* 107 */     this.jefe = jefe;
/*     */   }
/*     */   
/*     */   public EscCap getEscCap() {
/* 111 */     return this.escCap;
/*     */   }
/*     */   
/*     */   public void setEscCap(EscCap escCap) {
/* 115 */     this.escCap = escCap;
/*     */   }
/*     */   
/*     */   public EscDesplazamiento getIdDesp() {
/* 119 */     return this.idDesp;
/*     */   }
/*     */   
/*     */   public void setIdDesp(EscDesplazamiento idDesp) {
/* 123 */     this.idDesp = idDesp;
/*     */   }
/*     */   
/*     */   public Date getFechaIni() {
/* 127 */     return this.fechaIni;
/*     */   }
/*     */   
/*     */   public void setFechaIni(Date fechaIni) {
/* 131 */     this.fechaIni = fechaIni;
/*     */   }
/*     */   
/*     */   public Date getFechaFin() {
/* 135 */     return this.fechaFin;
/*     */   }
/*     */   
/*     */   public void setFechaFin(Date fechaFin) {
/* 139 */     this.fechaFin = fechaFin;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 144 */     int hash = 0;
/* 145 */     hash += (this.idRot != null) ? this.idRot.hashCode() : 0;
/* 146 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 152 */     if (!(object instanceof EscRotacion)) {
/* 153 */       return false;
/*     */     }
/* 155 */     EscRotacion other = (EscRotacion)object;
/* 156 */     if ((this.idRot == null && other.idRot != null) || (this.idRot != null && !this.idRot.equals(other.idRot))) {
/* 157 */       return false;
/*     */     }
/* 159 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 164 */     return "org.jsuns.escalafon.jpa.EscRotaciones[ idRot=" + this.idRot + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/EscRotacion.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */