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
/*     */ import javax.persistence.ManyToOne;
/*     */ import javax.persistence.Table;
/*     */ import javax.persistence.Temporal;
/*     */ import javax.persistence.TemporalType;
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "esc_reposiciones")
/*     */ public class EscReposicion
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id_rep")
/*     */   private Integer idRep;
/*     */   @Column(name = "id_dtra")
/*     */   private String idDtra;
/*     */   @Column(name = "mencion")
/*     */   private String mencion;
/*     */   @Column(name = "fecha_rep")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechaRep;
/*     */   @Column(name = "fecha_ini")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechaIni;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "activo")
/*     */   private boolean activo;
/*     */   @JoinColumn(name = "id", referencedColumnName = "id")
/*     */   @ManyToOne(optional = false)
/*     */   private Demerit id;
/*     */   @JoinColumn(name = "id_esc", referencedColumnName = "id_esc")
/*     */   @ManyToOne(optional = false)
/*     */   private Employee employee;
/*     */   
/*     */   public EscReposicion() {}
/*     */   
/*     */   public EscReposicion(Integer idRep) {
/*  49 */     this.idRep = idRep;
/*     */   }
/*     */   
/*     */   public EscReposicion(Integer idRep, boolean activo) {
/*  53 */     this.idRep = idRep;
/*  54 */     this.activo = activo;
/*     */   }
/*     */   
/*     */   public Integer getIdRep() {
/*  58 */     return this.idRep;
/*     */   }
/*     */   
/*     */   public void setIdRep(Integer idRep) {
/*  62 */     this.idRep = idRep;
/*     */   }
/*     */   
/*     */   public String getIdDtra() {
/*  66 */     return this.idDtra;
/*     */   }
/*     */   
/*     */   public void setIdDtra(String idDtra) {
/*  70 */     this.idDtra = idDtra;
/*     */   }
/*     */   
/*     */   public String getMencion() {
/*  74 */     return this.mencion;
/*     */   }
/*     */   
/*     */   public void setMencion(String mencion) {
/*  78 */     this.mencion = mencion;
/*     */   }
/*     */   
/*     */   public Date getFechaRep() {
/*  82 */     return this.fechaRep;
/*     */   }
/*     */   
/*     */   public void setFechaRep(Date fechaRep) {
/*  86 */     this.fechaRep = fechaRep;
/*     */   }
/*     */   
/*     */   public Date getFechaIni() {
/*  90 */     return this.fechaIni;
/*     */   }
/*     */   
/*     */   public void setFechaIni(Date fechaIni) {
/*  94 */     this.fechaIni = fechaIni;
/*     */   }
/*     */   
/*     */   public boolean getActivo() {
/*  98 */     return this.activo;
/*     */   }
/*     */   
/*     */   public void setActivo(boolean activo) {
/* 102 */     this.activo = activo;
/*     */   }
/*     */   
/*     */   public Demerit getId() {
/* 106 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(Demerit id) {
/* 110 */     this.id = id;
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
/*     */   
/*     */   public int hashCode() {
/* 123 */     int hash = 0;
/* 124 */     hash += (this.idRep != null) ? this.idRep.hashCode() : 0;
/* 125 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 131 */     if (!(object instanceof EscReposicion)) {
/* 132 */       return false;
/*     */     }
/* 134 */     EscReposicion other = (EscReposicion)object;
/* 135 */     if ((this.idRep == null && other.idRep != null) || (this.idRep != null && !this.idRep.equals(other.idRep))) {
/* 136 */       return false;
/*     */     }
/* 138 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 143 */     return "org.jsuns.escalafon.jpa.EscReposiciones[ idRep=" + this.idRep + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/EscReposicion.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */