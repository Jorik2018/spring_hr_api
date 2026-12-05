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
/*     */ @Table(name = "esc_nombramientos")
/*     */ public class EscNombramiento
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id_nom")
/*     */   private Integer idNom;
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
/*     */   @JoinColumns({@JoinColumn(name = "id_cap", referencedColumnName = "id_cap"), @JoinColumn(name = "id_dep", referencedColumnName = "id_dep")})
/*     */   @ManyToOne(optional = false)
/*     */   private EscCap escCap;
/*     */   @JoinColumn(name = "id_esc", referencedColumnName = "id_esc")
/*     */   @ManyToOne(optional = false)
/*     */   private Employee employee;
/*     */   
/*     */   public EscNombramiento() {}
/*     */   
/*     */   public EscNombramiento(Integer idNom) {
/*  49 */     this.idNom = idNom;
/*     */   }
/*     */   
/*     */   public EscNombramiento(Integer idNom, Date fechaNomb, String idDtra) {
/*  53 */     this.idNom = idNom;
/*  54 */     this.fechaNomb = fechaNomb;
/*  55 */     this.idDtra = idDtra;
/*     */   }
/*     */   
/*     */   public Integer getIdNom() {
/*  59 */     return this.idNom;
/*     */   }
/*     */   
/*     */   public void setIdNom(Integer idNom) {
/*  63 */     this.idNom = idNom;
/*     */   }
/*     */   
/*     */   public Date getFechaNomb() {
/*  67 */     return this.fechaNomb;
/*     */   }
/*     */   
/*     */   public void setFechaNomb(Date fechaNomb) {
/*  71 */     this.fechaNomb = fechaNomb;
/*     */   }
/*     */   
/*     */   public String getIdDtra() {
/*  75 */     return this.idDtra;
/*     */   }
/*     */   
/*     */   public void setIdDtra(String idDtra) {
/*  79 */     this.idDtra = idDtra;
/*     */   }
/*     */   
/*     */   public Date getFechaFin() {
/*  83 */     return this.fechaFin;
/*     */   }
/*     */   
/*     */   public void setFechaFin(Date fechaFin) {
/*  87 */     this.fechaFin = fechaFin;
/*     */   }
/*     */   
/*     */   public EscCap getEscCap() {
/*  91 */     return this.escCap;
/*     */   }
/*     */   
/*     */   public void setEscCap(EscCap escCap) {
/*  95 */     this.escCap = escCap;
/*     */   }
/*     */   
/*     */   public Employee getEmployee() {
/*  99 */     return this.employee;
/*     */   }
/*     */   
/*     */   public void setEmployee(Employee employee) {
/* 103 */     this.employee = employee;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 108 */     int hash = 0;
/* 109 */     hash += (this.idNom != null) ? this.idNom.hashCode() : 0;
/* 110 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 116 */     if (!(object instanceof EscNombramiento)) {
/* 117 */       return false;
/*     */     }
/* 119 */     EscNombramiento other = (EscNombramiento)object;
/* 120 */     if ((this.idNom == null && other.idNom != null) || (this.idNom != null && !this.idNom.equals(other.idNom))) {
/* 121 */       return false;
/*     */     }
/* 123 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 128 */     return "org.jsuns.escalafon.jpa.EscNombramientos[ idNom=" + this.idNom + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/EscNombramiento.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */