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
/*     */ @Table(name = "esc_contratos_doc")
/*     */ public class EscContratoDoc
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id_cnd")
/*     */   private Integer idCnd;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "fecha_ini")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechaIni;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "fecha_fin")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechaFin;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "estado")
/*     */   private boolean estado;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id_dtra")
/*     */   private String idDtra;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "horas")
/*     */   private short horas;
/*     */   @Column(name = "mencion")
/*     */   private String mencion;
/*     */   @Column(name = "periodo")
/*     */   private String periodo;
/*     */   @JoinColumns({@JoinColumn(name = "id_cap", referencedColumnName = "id_cap"), @JoinColumn(name = "id_dep", referencedColumnName = "id_dep")})
/*     */   @ManyToOne(optional = false)
/*     */   private EscCapDocente escCapDocente;
/*     */   @JoinColumn(name = "id_esc", referencedColumnName = "id_esc")
/*     */   @ManyToOne(optional = false)
/*     */   private Employee employee;
/*     */   
/*     */   public EscContratoDoc() {}
/*     */   
/*     */   public EscContratoDoc(Integer idCnd) {
/*  60 */     this.idCnd = idCnd;
/*     */   }
/*     */   
/*     */   public EscContratoDoc(Integer idCnd, Date fechaIni, Date fechaFin, boolean estado, String idDtra, short horas) {
/*  64 */     this.idCnd = idCnd;
/*  65 */     this.fechaIni = fechaIni;
/*  66 */     this.fechaFin = fechaFin;
/*  67 */     this.estado = estado;
/*  68 */     this.idDtra = idDtra;
/*  69 */     this.horas = horas;
/*     */   }
/*     */   
/*     */   public Integer getIdCnd() {
/*  73 */     return this.idCnd;
/*     */   }
/*     */   
/*     */   public void setIdCnd(Integer idCnd) {
/*  77 */     this.idCnd = idCnd;
/*     */   }
/*     */   
/*     */   public Date getFechaIni() {
/*  81 */     return this.fechaIni;
/*     */   }
/*     */   
/*     */   public void setFechaIni(Date fechaIni) {
/*  85 */     this.fechaIni = fechaIni;
/*     */   }
/*     */   
/*     */   public Date getFechaFin() {
/*  89 */     return this.fechaFin;
/*     */   }
/*     */   
/*     */   public void setFechaFin(Date fechaFin) {
/*  93 */     this.fechaFin = fechaFin;
/*     */   }
/*     */   
/*     */   public boolean getEstado() {
/*  97 */     return this.estado;
/*     */   }
/*     */   
/*     */   public void setEstado(boolean estado) {
/* 101 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public String getIdDtra() {
/* 105 */     return this.idDtra;
/*     */   }
/*     */   
/*     */   public void setIdDtra(String idDtra) {
/* 109 */     this.idDtra = idDtra;
/*     */   }
/*     */   
/*     */   public short getHoras() {
/* 113 */     return this.horas;
/*     */   }
/*     */   
/*     */   public void setHoras(short horas) {
/* 117 */     this.horas = horas;
/*     */   }
/*     */   
/*     */   public String getMencion() {
/* 121 */     return this.mencion;
/*     */   }
/*     */   
/*     */   public void setMencion(String mencion) {
/* 125 */     this.mencion = mencion;
/*     */   }
/*     */   
/*     */   public String getPeriodo() {
/* 129 */     return this.periodo;
/*     */   }
/*     */   
/*     */   public void setPeriodo(String periodo) {
/* 133 */     this.periodo = periodo;
/*     */   }
/*     */   
/*     */   public EscCapDocente getEscCapDocente() {
/* 137 */     return this.escCapDocente;
/*     */   }
/*     */   
/*     */   public void setEscCapDocente(EscCapDocente escCapDocente) {
/* 141 */     this.escCapDocente = escCapDocente;
/*     */   }
/*     */   
/*     */   public Employee getEmployee() {
/* 145 */     return this.employee;
/*     */   }
/*     */   
/*     */   public void setEmployee(Employee employee) {
/* 149 */     this.employee = employee;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 154 */     int hash = 0;
/* 155 */     hash += (this.idCnd != null) ? this.idCnd.hashCode() : 0;
/* 156 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 162 */     if (!(object instanceof EscContratoDoc)) {
/* 163 */       return false;
/*     */     }
/* 165 */     EscContratoDoc other = (EscContratoDoc)object;
/* 166 */     if ((this.idCnd == null && other.idCnd != null) || (this.idCnd != null && !this.idCnd.equals(other.idCnd))) {
/* 167 */       return false;
/*     */     }
/* 169 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 174 */     return "org.jsuns.escalafon.jpa.EscContratosDoc[ idCnd=" + this.idCnd + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/EscContratoDoc.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */