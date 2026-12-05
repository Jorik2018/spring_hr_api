/*     */ package gob.regionancash.hd.jpa;
/*     */ 
/*     */ import gob.regionancash.rh.jpa.Employee;
/*     */ import java.io.Serializable;
/*     */ import java.util.Date;
/*     */ import javax.persistence.Basic;
/*     */ import javax.persistence.Column;
/*     */ import javax.persistence.Entity;
/*     */ import javax.persistence.GeneratedValue;
/*     */ import javax.persistence.GenerationType;
/*     */ import javax.persistence.Id;
/*     */ import javax.persistence.JoinColumn;
/*     */ import javax.persistence.ManyToOne;
/*     */ import javax.persistence.Table;
/*     */ import javax.persistence.Temporal;
/*     */ import javax.persistence.TemporalType;
/*     */ import javax.validation.constraints.NotNull;
/*     */ 
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "org_contrato")
/*     */ @MenuItem(name = "contract")
/*     */ public class OrgContrato
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id_co")
/*     */   private Integer id;
/*     */   @Column(name = "horas")
/*     */   private Float horas;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Column(name = "id_modalidad")
/*     */   private int idModalidad;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Column(name = "fecha_ini")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechaIni;
/*     */   @Column(name = "fecha_fin")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechaFin;
/*     */   @Column(name = "status")
/*     */   private Boolean status;
/*     */   @JoinColumn(name = "id_esc", referencedColumnName = "id_esc")
/*     */   @ManyToOne
/*     */   @Autocomplete
/*     */   private Employee employee;
/*     */   @JoinColumn(name = "id_dtra", referencedColumnName = "id_dtra")
/*     */   @ManyToOne
/*     */   @Autocomplete
/*     */   private OrgResolucion document;
/*     */   @JoinColumn(name = "id_cargo", referencedColumnName = "id_cargo")
/*     */   @ManyToOne
/*     */   @Autocomplete
/*     */   private PerCargoLaboral position;
/*     */   @JoinColumn(name = "id_nivel", referencedColumnName = "id_nivel_r")
/*     */   @ManyToOne
/*     */   private PerNivelRemunerativo nivel;
/*     */   
/*     */   public OrgContrato() {}
/*     */   
/*     */   public OrgContrato(Integer idCo) {
/*  68 */     this.id = idCo;
/*     */   }
/*     */   
/*     */   public OrgContrato(Integer idCo, int idModalidad, Date fechaIni) {
/*  72 */     this.id = idCo;
/*  73 */     this.idModalidad = idModalidad;
/*  74 */     this.fechaIni = fechaIni;
/*     */   }
/*     */   
/*     */   public Integer getId() {
/*  78 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(Integer idCo) {
/*  82 */     this.id = idCo;
/*     */   }
/*     */   
/*     */   public Float getHoras() {
/*  86 */     return this.horas;
/*     */   }
/*     */   
/*     */   public void setHoras(Float horas) {
/*  90 */     this.horas = horas;
/*     */   }
/*     */   
/*     */   public int getIdModalidad() {
/*  94 */     return this.idModalidad;
/*     */   }
/*     */   
/*     */   public void setIdModalidad(int idModalidad) {
/*  98 */     this.idModalidad = idModalidad;
/*     */   }
/*     */   
/*     */   public Date getFechaIni() {
/* 102 */     return this.fechaIni;
/*     */   }
/*     */   
/*     */   public void setFechaIni(Date fechaIni) {
/* 106 */     this.fechaIni = fechaIni;
/*     */   }
/*     */   
/*     */   public Date getFechaFin() {
/* 110 */     return this.fechaFin;
/*     */   }
/*     */   
/*     */   public void setFechaFin(Date fechaFin) {
/* 114 */     this.fechaFin = fechaFin;
/*     */   }
/*     */   
/*     */   public Boolean getStatus() {
/* 118 */     return this.status;
/*     */   }
/*     */   
/*     */   public void setStatus(Boolean status) {
/* 122 */     this.status = status;
/*     */   }
/*     */   
/*     */   public Employee getEmployee() {
/* 126 */     return this.employee;
/*     */   }
/*     */   
/*     */   public void setEmployee(Employee employee) {
/* 130 */     this.employee = employee;
/*     */   }
/*     */   
/*     */   public OrgResolucion getDocument() {
/* 134 */     return this.document;
/*     */   }
/*     */   
/*     */   public void setDocument(OrgResolucion document) {
/* 138 */     this.document = document;
/*     */   }
/*     */   
/*     */   public PerCargoLaboral getPosition() {
/* 142 */     return this.position;
/*     */   }
/*     */   
/*     */   public void setPosition(PerCargoLaboral position) {
/* 146 */     this.position = position;
/*     */   }
/*     */   
/*     */   public PerNivelRemunerativo getNivel() {
/* 150 */     return this.nivel;
/*     */   }
/*     */   
/*     */   public void setNivel(PerNivelRemunerativo nivel) {
/* 154 */     this.nivel = nivel;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 159 */     int hash = 0;
/* 160 */     hash += (this.id != null) ? this.id.hashCode() : 0;
/* 161 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 167 */     if (!(object instanceof OrgContrato)) {
/* 168 */       return false;
/*     */     }
/* 170 */     OrgContrato other = (OrgContrato)object;
/* 171 */     if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
/* 172 */       return false;
/*     */     }
/* 174 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 179 */     return "gob.regionancash.hd.jpa.OrgContrato[ idCo=" + this.id + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/hd/jpa/OrgContrato.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */