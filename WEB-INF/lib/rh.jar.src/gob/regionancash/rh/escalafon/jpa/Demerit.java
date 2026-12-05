/*     */ package gob.regionancash.rh.escalafon.jpa;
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
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "esc_demeritos")
/*     */ public class Demerit
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Column(name = "id")
/*     */   private Integer id;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id_dtra")
/*     */   private String document;
/*     */   @Column(name = "mencion")
/*     */   private String mencion;
/*     */   @Column(name = "dias_sancion")
/*     */   private Short diasSancion;
/*     */   @Column(name = "fecha_ini")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechaIni;
/*     */   @Column(name = "fecha_fin")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechaFin;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "fecha_dem")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechaDem;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "activo")
/*     */   private boolean activo;
/*     */   @Column(name = "observacion")
/*     */   private String observation;
/*     */   @Column(name = "id_esc")
/*     */   private Integer employeeId;
/*     */   @JoinColumn(name = "id_esc", referencedColumnName = "id_esc", insertable = false, updatable = false)
/*     */   @ManyToOne(optional = false)
/*     */   private Employee employee;
/*     */   @JoinColumn(name = "id_tf", referencedColumnName = "id_tf")
/*     */   @ManyToOne(optional = true)
/*     */   private FaultType faultType;
/*     */   @JoinColumn(name = "id_ts", referencedColumnName = "id_ts")
/*     */   @ManyToOne(optional = false)
/*     */   private SanctionType sanctionType;
/*     */   
/*     */   public Demerit() {}
/*     */   
/*     */   public Demerit(Integer id) {
/*  65 */     this.id = id;
/*     */   }
/*     */   
/*     */   public Integer getEmployeeId() {
/*  69 */     return this.employeeId;
/*     */   }
/*     */   
/*     */   public void setEmployeeId(Integer employeeId) {
/*  73 */     this.employeeId = employeeId;
/*     */   }
/*     */   
/*     */   public Integer getId() {
/*  77 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(Integer id) {
/*  81 */     this.id = id;
/*     */   }
/*     */   
/*     */   public String getMencion() {
/*  85 */     return this.mencion;
/*     */   }
/*     */   
/*     */   public void setMencion(String mencion) {
/*  89 */     this.mencion = mencion;
/*     */   }
/*     */   
/*     */   public Short getDiasSancion() {
/*  93 */     return this.diasSancion;
/*     */   }
/*     */   
/*     */   public void setDiasSancion(Short diasSancion) {
/*  97 */     this.diasSancion = diasSancion;
/*     */   }
/*     */   
/*     */   public Date getFechaIni() {
/* 101 */     return this.fechaIni;
/*     */   }
/*     */   
/*     */   public void setFechaIni(Date fechaIni) {
/* 105 */     this.fechaIni = fechaIni;
/*     */   }
/*     */   
/*     */   public Date getFechaFin() {
/* 109 */     return this.fechaFin;
/*     */   }
/*     */   
/*     */   public void setFechaFin(Date fechaFin) {
/* 113 */     this.fechaFin = fechaFin;
/*     */   }
/*     */   
/*     */   public String getDocument() {
/* 117 */     return this.document;
/*     */   }
/*     */   
/*     */   public void setDocument(String document) {
/* 121 */     this.document = document;
/*     */   }
/*     */   
/*     */   public String getObservation() {
/* 125 */     return this.observation;
/*     */   }
/*     */   
/*     */   public void setObservation(String observation) {
/* 129 */     this.observation = observation;
/*     */   }
/*     */   
/*     */   public SanctionType getSanctionType() {
/* 133 */     return this.sanctionType;
/*     */   }
/*     */   
/*     */   public void setSanctionType(SanctionType sanctionType) {
/* 137 */     this.sanctionType = sanctionType;
/*     */   }
/*     */   
/*     */   public Date getFechaDem() {
/* 141 */     return this.fechaDem;
/*     */   }
/*     */   
/*     */   public void setFechaDem(Date fechaDem) {
/* 145 */     this.fechaDem = fechaDem;
/*     */   }
/*     */   
/*     */   public boolean getActivo() {
/* 149 */     return this.activo;
/*     */   }
/*     */   
/*     */   public void setActivo(boolean activo) {
/* 153 */     this.activo = activo;
/*     */   }
/*     */   
/*     */   public Employee getEmployee() {
/* 157 */     return this.employee;
/*     */   }
/*     */   
/*     */   public void setEmployee(Employee employee) {
/* 161 */     this.employee = employee;
/*     */   }
/*     */   
/*     */   public FaultType getFaultType() {
/* 165 */     return this.faultType;
/*     */   }
/*     */   
/*     */   public void setFaultType(FaultType faultType) {
/* 169 */     this.faultType = faultType;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 174 */     int hash = 0;
/* 175 */     hash += (this.id != null) ? this.id.hashCode() : 0;
/* 176 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 182 */     if (!(object instanceof Demerit)) {
/* 183 */       return false;
/*     */     }
/* 185 */     Demerit other = (Demerit)object;
/* 186 */     if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
/* 187 */       return false;
/*     */     }
/* 189 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 194 */     return "org.jsuns.escalafon.jpa.EscDemeritos[ id=" + this.id + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/Demerit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */