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
/*     */ @Table(name = "esc_nombramientos_doc")
/*     */ public class EscNombramientoDoc
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id_nomd")
/*     */   private Integer idNomd;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "fecha_nomb")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechaNomb;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id_dtra")
/*     */   private String idDtra;
/*     */   @Column(name = "fecha_fin")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechaFin;
/*     */   @Column(name = "horas")
/*     */   private Short horas;
/*     */   @Column(name = "estado")
/*     */   private Boolean estado;
/*     */   @JoinColumns({@JoinColumn(name = "id_cap", referencedColumnName = "id_cap"), @JoinColumn(name = "id_dep", referencedColumnName = "id_dep")})
/*     */   @ManyToOne(optional = false)
/*     */   private EscCapDocente escCapDocente;
/*     */   @JoinColumn(name = "id_esc", referencedColumnName = "id_esc")
/*     */   @ManyToOne(optional = false)
/*     */   private Employee employee;
/*     */   
/*     */   public EscNombramientoDoc() {}
/*     */   
/*     */   public EscNombramientoDoc(Integer idNomd) {
/*  53 */     this.idNomd = idNomd;
/*     */   }
/*     */   
/*     */   public EscNombramientoDoc(Integer idNomd, Date fechaNomb, String idDtra) {
/*  57 */     this.idNomd = idNomd;
/*  58 */     this.fechaNomb = fechaNomb;
/*  59 */     this.idDtra = idDtra;
/*     */   }
/*     */   
/*     */   public Integer getIdNomd() {
/*  63 */     return this.idNomd;
/*     */   }
/*     */   
/*     */   public void setIdNomd(Integer idNomd) {
/*  67 */     this.idNomd = idNomd;
/*     */   }
/*     */   
/*     */   public Date getFechaNomb() {
/*  71 */     return this.fechaNomb;
/*     */   }
/*     */   
/*     */   public void setFechaNomb(Date fechaNomb) {
/*  75 */     this.fechaNomb = fechaNomb;
/*     */   }
/*     */   
/*     */   public String getIdDtra() {
/*  79 */     return this.idDtra;
/*     */   }
/*     */   
/*     */   public void setIdDtra(String idDtra) {
/*  83 */     this.idDtra = idDtra;
/*     */   }
/*     */   
/*     */   public Date getFechaFin() {
/*  87 */     return this.fechaFin;
/*     */   }
/*     */   
/*     */   public void setFechaFin(Date fechaFin) {
/*  91 */     this.fechaFin = fechaFin;
/*     */   }
/*     */   
/*     */   public Short getHoras() {
/*  95 */     return this.horas;
/*     */   }
/*     */   
/*     */   public void setHoras(Short horas) {
/*  99 */     this.horas = horas;
/*     */   }
/*     */   
/*     */   public Boolean getEstado() {
/* 103 */     return this.estado;
/*     */   }
/*     */   
/*     */   public void setEstado(Boolean estado) {
/* 107 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public EscCapDocente getEscCapDocente() {
/* 111 */     return this.escCapDocente;
/*     */   }
/*     */   
/*     */   public void setEscCapDocente(EscCapDocente escCapDocente) {
/* 115 */     this.escCapDocente = escCapDocente;
/*     */   }
/*     */   
/*     */   public Employee getEmployee() {
/* 119 */     return this.employee;
/*     */   }
/*     */   
/*     */   public void setEmployee(Employee employee) {
/* 123 */     this.employee = employee;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 128 */     int hash = 0;
/* 129 */     hash += (this.idNomd != null) ? this.idNomd.hashCode() : 0;
/* 130 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 136 */     if (!(object instanceof EscNombramientoDoc)) {
/* 137 */       return false;
/*     */     }
/* 139 */     EscNombramientoDoc other = (EscNombramientoDoc)object;
/* 140 */     if ((this.idNomd == null && other.idNomd != null) || (this.idNomd != null && !this.idNomd.equals(other.idNomd))) {
/* 141 */       return false;
/*     */     }
/* 143 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 148 */     return "org.jsuns.escalafon.jpa.EscNombramientosDoc[ idNomd=" + this.idNomd + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/EscNombramientoDoc.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */