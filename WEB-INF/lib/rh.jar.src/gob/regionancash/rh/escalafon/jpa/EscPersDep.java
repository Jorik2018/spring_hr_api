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
/*     */ import javax.xml.bind.annotation.XmlRootElement;
/*     */ 
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "esc_pers_dep")
/*     */ @XmlRootElement
/*     */ public class EscPersDep
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id_pd")
/*     */   private Integer idPd;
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
/*     */   public EscPersDep() {}
/*     */   
/*     */   public EscPersDep(Integer idPd) {
/*  55 */     this.idPd = idPd;
/*     */   }
/*     */   
/*     */   public EscPersDep(Integer idPd, boolean estado) {
/*  59 */     this.idPd = idPd;
/*  60 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public Integer getIdPd() {
/*  64 */     return this.idPd;
/*     */   }
/*     */   
/*     */   public void setIdPd(Integer idPd) {
/*  68 */     this.idPd = idPd;
/*     */   }
/*     */   
/*     */   public Date getFecInicio() {
/*  72 */     return this.fecInicio;
/*     */   }
/*     */   
/*     */   public void setFecInicio(Date fecInicio) {
/*  76 */     this.fecInicio = fecInicio;
/*     */   }
/*     */   
/*     */   public Date getFecFin() {
/*  80 */     return this.fecFin;
/*     */   }
/*     */   
/*     */   public void setFecFin(Date fecFin) {
/*  84 */     this.fecFin = fecFin;
/*     */   }
/*     */   
/*     */   public boolean getEstado() {
/*  88 */     return this.estado;
/*     */   }
/*     */   
/*     */   public void setEstado(boolean estado) {
/*  92 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public String getIdDtra() {
/*  96 */     return this.idDtra;
/*     */   }
/*     */   
/*     */   public void setIdDtra(String idDtra) {
/* 100 */     this.idDtra = idDtra;
/*     */   }
/*     */   
/*     */   public EscCap getEscCap() {
/* 104 */     return this.escCap;
/*     */   }
/*     */   
/*     */   public void setEscCap(EscCap escCap) {
/* 108 */     this.escCap = escCap;
/*     */   }
/*     */   
/*     */   public EscDesplazamiento getIdDesp() {
/* 112 */     return this.idDesp;
/*     */   }
/*     */   
/*     */   public void setIdDesp(EscDesplazamiento idDesp) {
/* 116 */     this.idDesp = idDesp;
/*     */   }
/*     */   
/*     */   public Employee getEmployee() {
/* 120 */     return this.employee;
/*     */   }
/*     */   
/*     */   public void setEmployee(Employee employee) {
/* 124 */     this.employee = employee;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 130 */     int hash = 0;
/* 131 */     hash += (this.idPd != null) ? this.idPd.hashCode() : 0;
/* 132 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 138 */     if (!(object instanceof EscPersDep)) {
/* 139 */       return false;
/*     */     }
/* 141 */     EscPersDep other = (EscPersDep)object;
/* 142 */     if ((this.idPd == null && other.idPd != null) || (this.idPd != null && !this.idPd.equals(other.idPd))) {
/* 143 */       return false;
/*     */     }
/* 145 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 150 */     return "org.jsuns.escalafon.jpa.EscPersDep[ idPd=" + this.idPd + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/EscPersDep.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */