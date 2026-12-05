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
/*     */ import javax.persistence.Transient;
/*     */ import org.isobit.directory.jpa.Company;
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "esc_capacitacion")
/*     */ public class EscCapacitacion
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id")
/*     */   private Integer id;
/*     */   @JoinColumn(name = "id_esc", referencedColumnName = "id_esc")
/*     */   @ManyToOne(optional = false)
/*     */   private Employee employee;
/*     */   @JoinColumn(name = "id_cc", referencedColumnName = "id_cc")
/*     */   @ManyToOne(optional = false)
/*     */   private EscCondicionCap condition;
/*     */   @JoinColumn(name = "id_tc", referencedColumnName = "id_tc")
/*     */   @ManyToOne(optional = false)
/*     */   private EscTipoCap type;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "capacitacion")
/*     */   private String denomination;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "fecha_ini")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechaIni;
/*     */   @Column(name = "id_pl")
/*     */   private Integer idPl;
/*     */   @Column(name = "fecha_fin")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechaFin;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id_inst")
/*     */   private int companyId;
/*     */   @JoinColumn(name = "id_inst", referencedColumnName = "id_dir", insertable = false, updatable = false)
/*     */   @ManyToOne(optional = false)
/*     */   private Company institution;
/*     */   @Transient
/*     */   private Company company;
/*     */   @Column(name = "horas")
/*     */   private Short hours;
/*     */   @Column(name = "horas_text")
/*     */   private String horasText;
/*     */   @Column(name = "mencion")
/*     */   private String mencion;
/*     */   @Transient
/*     */   private Object ext;
/*     */   
/*     */   public Object getExt() {
/*  70 */     return this.ext;
/*     */   }
/*     */   
/*     */   public void setExt(Object ext) {
/*  74 */     this.ext = ext;
/*     */   }
/*     */   
/*     */   public Company getCompany() {
/*  78 */     return this.company;
/*     */   }
/*     */   
/*     */   public void setCompany(Company institucion) {
/*  82 */     this.company = institucion;
/*     */   }
/*     */ 
/*     */   
/*     */   public EscCapacitacion() {}
/*     */   
/*     */   public EscCapacitacion(Integer id) {
/*  89 */     this.id = id;
/*     */   }
/*     */   
/*     */   public Integer getId() {
/*  93 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(Integer id) {
/*  97 */     this.id = id;
/*     */   }
/*     */   
/*     */   public Employee getEmployee() {
/* 101 */     return this.employee;
/*     */   }
/*     */   
/*     */   public void setEmployee(Employee employee) {
/* 105 */     this.employee = employee;
/*     */   }
/*     */   
/*     */   public EscCondicionCap getCondition() {
/* 109 */     return this.condition;
/*     */   }
/*     */   
/*     */   public void setCondition(EscCondicionCap condition) {
/* 113 */     this.condition = condition;
/*     */   }
/*     */   
/*     */   public EscTipoCap getType() {
/* 117 */     return this.type;
/*     */   }
/*     */   
/*     */   public void setType(EscTipoCap type) {
/* 121 */     this.type = type;
/*     */   }
/*     */   
/*     */   public String getDenomination() {
/* 125 */     return this.denomination;
/*     */   }
/*     */   
/*     */   public void setDenomination(String denomination) {
/* 129 */     this.denomination = denomination;
/*     */   }
/*     */   
/*     */   public Date getFechaIni() {
/* 133 */     return this.fechaIni;
/*     */   }
/*     */   
/*     */   public void setFechaIni(Date fechaIni) {
/* 137 */     this.fechaIni = fechaIni;
/*     */   }
/*     */   
/*     */   public Integer getIdPl() {
/* 141 */     return this.idPl;
/*     */   }
/*     */   
/*     */   public void setIdPl(Integer idPl) {
/* 145 */     this.idPl = idPl;
/*     */   }
/*     */   
/*     */   public Date getFechaFin() {
/* 149 */     return this.fechaFin;
/*     */   }
/*     */   
/*     */   public void setFechaFin(Date fechaFin) {
/* 153 */     this.fechaFin = fechaFin;
/*     */   }
/*     */   
/*     */   public int getCompanyId() {
/* 157 */     return this.companyId;
/*     */   }
/*     */   
/*     */   public void setCompanyId(int companyId) {
/* 161 */     this.companyId = companyId;
/*     */   }
/*     */   
/*     */   public Company getInstitution() {
/* 165 */     return this.institution;
/*     */   }
/*     */   
/*     */   public void setInstitution(Company institution) {
/* 169 */     this.institution = institution;
/* 170 */     setCompanyId((institution != null) ? institution.getId().intValue() : 0);
/*     */   }
/*     */   
/*     */   public Short getHours() {
/* 174 */     return this.hours;
/*     */   }
/*     */   
/*     */   public void setHours(Short hours) {
/* 178 */     this.hours = hours;
/*     */   }
/*     */   
/*     */   public String getHorasText() {
/* 182 */     return this.horasText;
/*     */   }
/*     */   
/*     */   public void setHorasText(String horasText) {
/* 186 */     this.horasText = horasText;
/*     */   }
/*     */   
/*     */   public String getMencion() {
/* 190 */     return this.mencion;
/*     */   }
/*     */   
/*     */   public void setMencion(String mencion) {
/* 194 */     this.mencion = mencion;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 199 */     int hash = 0;
/* 200 */     hash += (this.id != null) ? this.id.hashCode() : 0;
/* 201 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 207 */     if (!(object instanceof EscCapacitacion)) {
/* 208 */       return false;
/*     */     }
/* 210 */     EscCapacitacion other = (EscCapacitacion)object;
/* 211 */     if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
/* 212 */       return false;
/*     */     }
/* 214 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 219 */     return "aa.EscCapacitacion[ id=" + this.id + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/EscCapacitacion.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */