/*     */ package gob.regionancash.rh.dto;
/*     */ import java.util.Date;
/*     */ import javax.persistence.Column;
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "rh_assist")
/*     */ public class AssistPeople implements Serializable {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id")
/*     */   private Integer id;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Column(name = "id_dir")
/*     */   private int idDir;
/*     */   @Transient
/*     */   private boolean early;
/*     */   @Size(max = 45)
/*     */   @Column(name = "contract_id")
/*     */   private String contractId;
/*     */   @Column(name = "date")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date date;
/*     */   @Column(name = "time")
/*     */   @Temporal(TemporalType.TIME)
/*     */   private Date time;
/*     */   @Column(name = "create_date")
/*     */   @Temporal(TemporalType.TIMESTAMP)
/*     */   private Date createDate;
/*     */   private int turno;
/*     */   private String fullName;
/*     */   private String dependency;
/*     */   private String position;
/*     */   
/*     */   public boolean isEarly() {
/*  38 */     return this.early;
/*     */   } private String code; private Date entryTime; private String entryDelay; private Long entryDelaySeconds; private Long outDelaySeconds; private Date breakTime; private String breakDelay; private Long breakDelaySeconds; private Date outTime; private String justification; private String aux; private String dayName; @Transient
/*     */   private List<Attendance> times;
/*     */   public String getDayName() {
/*  42 */     return this.dayName;
/*     */   }
/*     */   
/*     */   public void setDayName(String dayName) {
/*  46 */     this.dayName = dayName;
/*     */   }
/*     */   
/*     */   public void setEarly(boolean early) {
/*  50 */     this.early = early;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBreakDelay() {
/*  85 */     return this.breakDelay;
/*     */   }
/*     */   
/*     */   public void setBreakDelay(String breakDelay) {
/*  89 */     this.breakDelay = breakDelay;
/*     */   }
/*     */   
/*     */   public String getJustification() {
/*  93 */     return this.justification;
/*     */   }
/*     */   
/*     */   public void setJustification(String justification) {
/*  97 */     this.justification = justification;
/*     */   }
/*     */   
/*     */   public List<Attendance> getTimes() {
/* 101 */     return this.times;
/*     */   }
/*     */   
/*     */   public void setTimes(List<Attendance> times) {
/* 105 */     this.times = times;
/*     */   }
/*     */   
/*     */   public Long getOutDelaySeconds() {
/* 109 */     return this.outDelaySeconds;
/*     */   }
/*     */   
/*     */   public void setOutDelaySeconds(Long outDelaySeconds) {
/* 113 */     this.outDelaySeconds = outDelaySeconds;
/*     */   }
/*     */   
/*     */   public String getAux() {
/* 117 */     return this.aux;
/*     */   }
/*     */   
/*     */   public void setAux(String aux) {
/* 121 */     this.aux = aux;
/*     */   }
/*     */   
/*     */   public Date getDate() {
/* 125 */     return this.date;
/*     */   }
/*     */   
/*     */   public void setDate(Date date) {
/* 129 */     this.date = date;
/*     */   }
/*     */   
/*     */   public Date getTime() {
/* 133 */     return this.time;
/*     */   }
/*     */   
/*     */   public void setTime(Date time) {
/* 137 */     this.time = time;
/*     */   }
/*     */   
/*     */   public Date getEntryTime() {
/* 141 */     return this.entryTime;
/*     */   }
/*     */   
/*     */   public void setEntryTime(Date entryTime) {
/* 145 */     this.entryTime = entryTime;
/*     */   }
/*     */   
/*     */   public Long getEntryDelaySeconds() {
/* 149 */     return this.entryDelaySeconds;
/*     */   }
/*     */   
/*     */   public void setEntryDelaySeconds(Long entryDelaySeconds) {
/* 153 */     this.entryDelaySeconds = entryDelaySeconds;
/*     */   }
/*     */   
/*     */   public Long getBreakDelaySeconds() {
/* 157 */     return this.breakDelaySeconds;
/*     */   }
/*     */   
/*     */   public void setBreakDelaySeconds(Long breakDelaySeconds) {
/* 161 */     this.breakDelaySeconds = breakDelaySeconds;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEntryDelay() {
/* 167 */     return this.entryDelay;
/*     */   }
/*     */   
/*     */   public void setEntryDelay(String entryDelay) {
/* 171 */     this.entryDelay = entryDelay;
/*     */   }
/*     */   
/*     */   public Date getBreakTime() {
/* 175 */     return this.breakTime;
/*     */   }
/*     */   
/*     */   public void setBreakTime(Date breakTime) {
/* 179 */     this.breakTime = breakTime;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Date getOutTime() {
/* 185 */     return this.outTime;
/*     */   }
/*     */   
/*     */   public void setOutTime(Date outTime) {
/* 189 */     this.outTime = outTime;
/*     */   }
/*     */   
/*     */   public Integer getId() {
/* 193 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(Integer id) {
/* 197 */     this.id = id;
/*     */   }
/*     */   
/*     */   public int getTurno() {
/* 201 */     return this.turno;
/*     */   }
/*     */   
/*     */   public void setTurno(int turno) {
/* 205 */     this.turno = turno;
/*     */   }
/*     */   
/*     */   public int getIdDir() {
/* 209 */     return this.idDir;
/*     */   }
/*     */   
/*     */   public void setIdDir(int idDir) {
/* 213 */     this.idDir = idDir;
/*     */   }
/*     */   
/*     */   public String getContractId() {
/* 217 */     return this.contractId;
/*     */   }
/*     */   
/*     */   public void setContractId(String contractId) {
/* 221 */     this.contractId = contractId;
/*     */   }
/*     */   
/*     */   public Date getCreateDate() {
/* 225 */     return this.createDate;
/*     */   }
/*     */   
/*     */   public void setCreateDate(Date createDate) {
/* 229 */     this.createDate = createDate;
/*     */   }
/*     */   
/*     */   public String getFullName() {
/* 233 */     return this.fullName;
/*     */   }
/*     */   
/*     */   public void setFullName(String fullName) {
/* 237 */     this.fullName = fullName;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 242 */     int hash = 0;
/* 243 */     hash += (this.id != null) ? this.id.hashCode() : 0;
/* 244 */     return hash;
/*     */   }
/*     */   
/*     */   public String getDependency() {
/* 248 */     return this.dependency;
/*     */   }
/*     */   
/*     */   public void setDependency(String dependency) {
/* 252 */     this.dependency = dependency;
/*     */   }
/*     */   
/*     */   public String getPosition() {
/* 256 */     return this.position;
/*     */   }
/*     */   
/*     */   public void setPosition(String position) {
/* 260 */     this.position = position;
/*     */   }
/*     */   
/*     */   public String getCode() {
/* 264 */     return this.code;
/*     */   }
/*     */   
/*     */   public void setCode(String code) {
/* 268 */     this.code = code;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 274 */     if (!(object instanceof AssistPeople)) {
/* 275 */       return false;
/*     */     }
/* 277 */     AssistPeople other = (AssistPeople)object;
/* 278 */     if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
/* 279 */       return false;
/*     */     }
/* 281 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 286 */     return "gob.regionancash.rh.rest.RhAssist[ id=" + this.id + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/dto/AssistPeople.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */