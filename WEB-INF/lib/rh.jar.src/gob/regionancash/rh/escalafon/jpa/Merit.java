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
/*     */ import javax.persistence.Table;
/*     */ import javax.persistence.Temporal;
/*     */ import javax.persistence.TemporalType;
/*     */ import javax.persistence.Transient;
/*     */ import javax.validation.constraints.NotNull;
/*     */ import javax.validation.constraints.Size;
/*     */ 
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "esc_merit")
/*     */ public class Merit
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id")
/*     */   private Integer id;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Column(name = "employee_id")
/*     */   private int employeeId;
/*     */   @Transient
/*     */   private Employee employee;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Size(min = 1, max = 60)
/*     */   @Column(name = "document")
/*     */   private String document;
/*     */   @Size(max = 200)
/*     */   @Column(name = "reason")
/*     */   private String reason;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Column(name = "fecha")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fecha;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Column(name = "activo")
/*     */   private boolean activo;
/*     */   @Size(max = 200)
/*     */   @Column(name = "observation")
/*     */   private String observation;
/*     */   
/*     */   public Merit() {}
/*     */   
/*     */   public Merit(Integer id) {
/*  62 */     this.id = id;
/*     */   }
/*     */   
/*     */   public Integer getId() {
/*  66 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(Integer id) {
/*  70 */     this.id = id;
/*     */   }
/*     */   
/*     */   public Employee getEmployee() {
/*  74 */     return this.employee;
/*     */   }
/*     */   
/*     */   public void setEmployee(Employee employee) {
/*  78 */     this.employee = employee;
/*     */   }
/*     */   
/*     */   public int getEmployeeId() {
/*  82 */     return this.employeeId;
/*     */   }
/*     */   
/*     */   public void setEmployeeId(int employeeId) {
/*  86 */     this.employeeId = employeeId;
/*     */   }
/*     */   
/*     */   public String getDocument() {
/*  90 */     return this.document;
/*     */   }
/*     */   
/*     */   public void setDocument(String document) {
/*  94 */     this.document = document;
/*     */   }
/*     */   
/*     */   public String getReason() {
/*  98 */     return this.reason;
/*     */   }
/*     */   
/*     */   public void setReason(String reason) {
/* 102 */     this.reason = reason;
/*     */   }
/*     */   
/*     */   public Date getFecha() {
/* 106 */     return this.fecha;
/*     */   }
/*     */   
/*     */   public void setFecha(Date fecha) {
/* 110 */     this.fecha = fecha;
/*     */   }
/*     */   
/*     */   public boolean getActivo() {
/* 114 */     return this.activo;
/*     */   }
/*     */   
/*     */   public void setActivo(boolean activo) {
/* 118 */     this.activo = activo;
/*     */   }
/*     */   
/*     */   public String getObservation() {
/* 122 */     return this.observation;
/*     */   }
/*     */   
/*     */   public void setObservation(String observation) {
/* 126 */     this.observation = observation;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 131 */     int hash = 0;
/* 132 */     hash += (this.id != null) ? this.id.hashCode() : 0;
/* 133 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 139 */     if (!(object instanceof Merit)) {
/* 140 */       return false;
/*     */     }
/* 142 */     Merit other = (Merit)object;
/* 143 */     if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
/* 144 */       return false;
/*     */     }
/* 146 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 151 */     return "gob.regionancash.rh.escalafon.jpa.EscMerit[ id=" + this.id + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/Merit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */