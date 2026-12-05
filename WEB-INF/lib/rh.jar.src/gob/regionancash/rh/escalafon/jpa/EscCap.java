/*     */ package gob.regionancash.rh.escalafon.jpa;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.List;
/*     */ import javax.persistence.Basic;
/*     */ import javax.persistence.CascadeType;
/*     */ import javax.persistence.Column;
/*     */ import javax.persistence.EmbeddedId;
/*     */ import javax.persistence.Entity;
/*     */ import javax.persistence.JoinColumn;
/*     */ import javax.persistence.ManyToOne;
/*     */ import javax.persistence.OneToMany;
/*     */ import javax.persistence.Table;
/*     */ import javax.xml.bind.annotation.XmlTransient;
/*     */ import org.isobit.directory.jpa.Dependency;
/*     */ import org.isobit.util.XUtil;
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "esc_cap")
/*     */ public class EscCap
/*     */   implements Serializable {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @EmbeddedId
/*     */   protected EscCapPK escCapPK;
/*     */   @Column(name = "codigo")
/*     */   private String codigo;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "cargo")
/*     */   private String cargo;
/*     */   @Column(name = "observaciones")
/*     */   private String observaciones;
/*     */   @Column(name = "nro_cargo")
/*     */   private Short nroCargo;
/*     */   @Column(name = "total_necesario")
/*     */   private Short totalNecesario;
/*     */   @Column(name = "previstos")
/*     */   private Short previstos;
/*     */   @Column(name = "nombrados")
/*     */   private Short nombrados;
/*     */   @Column(name = "contratados")
/*     */   private Short contratados;
/*     */   @Column(name = "vacantes")
/*     */   private Short vacantes;
/*     */   @JoinColumn(name = "id_hist_cap", referencedColumnName = "id_hist_cap")
/*     */   @ManyToOne
/*     */   private EscHistoriaCap idHistCap;
/*     */   @JoinColumn(name = "id_nivel", referencedColumnName = "id_nivel")
/*     */   @ManyToOne
/*     */   private EscNivelRemunerativo nivelRem;
/*     */   @OneToMany(cascade = {CascadeType.ALL}, mappedBy = "escCap")
/*     */   private List<EscPersDep> escPersDepList;
/*     */   @OneToMany(cascade = {CascadeType.ALL}, mappedBy = "escCap")
/*     */   private List<EscRotacion> escRotacionesList;
/*     */   @OneToMany(cascade = {CascadeType.ALL}, mappedBy = "escCap")
/*     */   private List<EscPromocion> escPromocionesList;
/*     */   @OneToMany(cascade = {CascadeType.ALL}, mappedBy = "escCap")
/*     */   private List<EscRotacionCas> escRotacionesCasList;
/*     */   @JoinColumn(name = "id_dep", referencedColumnName = "id_dep", insertable = false, updatable = false)
/*     */   @ManyToOne(optional = false)
/*     */   private Dependency dependency;
/*     */   
/*     */   public EscCap() {}
/*     */   
/*     */   public EscCap(EscCapPK escCapPK) {
/*  65 */     this.escCapPK = escCapPK;
/*     */   }
/*     */   
/*     */   public EscCap(EscCapPK escCapPK, String cargo) {
/*  69 */     this.escCapPK = escCapPK;
/*  70 */     this.cargo = cargo;
/*     */   }
/*     */   
/*     */   public EscCap(int idCap, int idDep) {
/*  74 */     this.escCapPK = new EscCapPK(idCap, idDep);
/*     */   }
/*     */   
/*     */   public EscCapPK getEscCapPK() {
/*  78 */     return this.escCapPK;
/*     */   }
/*     */   
/*     */   public void setEscCapPK(EscCapPK escCapPK) {
/*  82 */     this.escCapPK = escCapPK;
/*     */   }
/*     */   
/*     */   public Dependency getDependency() {
/*  86 */     return this.dependency;
/*     */   }
/*     */   
/*     */   public void setDependency(Dependency dependencia) {
/*  90 */     this.dependency = dependencia;
/*     */   }
/*     */   
/*     */   public String getCodigo() {
/*  94 */     return this.codigo;
/*     */   }
/*     */   
/*     */   public void setCodigo(String codigo) {
/*  98 */     this.codigo = codigo;
/*     */   }
/*     */   
/*     */   public String getCargo() {
/* 102 */     return this.cargo;
/*     */   }
/*     */   
/*     */   public void setCargo(String cargo) {
/* 106 */     this.cargo = cargo;
/*     */   }
/*     */   
/*     */   public String getObservaciones() {
/* 110 */     return this.observaciones;
/*     */   }
/*     */   
/*     */   public void setObservaciones(String observaciones) {
/* 114 */     this.observaciones = observaciones;
/*     */   }
/*     */   
/*     */   public Short getNroCargo() {
/* 118 */     return this.nroCargo;
/*     */   }
/*     */   
/*     */   public void setNroCargo(Short nroCargo) {
/* 122 */     this.nroCargo = nroCargo;
/*     */   }
/*     */   
/*     */   public Short getTotalNecesario() {
/* 126 */     return this.totalNecesario;
/*     */   }
/*     */   
/*     */   public void setTotalNecesario(Short totalNecesario) {
/* 130 */     this.totalNecesario = totalNecesario;
/*     */   }
/*     */   
/*     */   public Short getPrevistos() {
/* 134 */     return this.previstos;
/*     */   }
/*     */   
/*     */   public void setPrevistos(Short previstos) {
/* 138 */     this.previstos = previstos;
/*     */   }
/*     */   
/*     */   public Short getNombrados() {
/* 142 */     return this.nombrados;
/*     */   }
/*     */   
/*     */   public void setNombrados(Short nombrados) {
/* 146 */     this.nombrados = nombrados;
/*     */   }
/*     */   
/*     */   public Short getContratados() {
/* 150 */     return this.contratados;
/*     */   }
/*     */   
/*     */   public void setContratados(Short contratados) {
/* 154 */     this.contratados = contratados;
/*     */   }
/*     */   
/*     */   public Short getVacantes() {
/* 158 */     return this.vacantes;
/*     */   }
/*     */   
/*     */   public void setVacantes(Short vacantes) {
/* 162 */     this.vacantes = vacantes;
/*     */   }
/*     */   
/*     */   public EscHistoriaCap getIdHistCap() {
/* 166 */     return this.idHistCap;
/*     */   }
/*     */   
/*     */   public void setIdHistCap(EscHistoriaCap idHistCap) {
/* 170 */     this.idHistCap = idHistCap;
/*     */   }
/*     */   
/*     */   public EscNivelRemunerativo getNivelRem() {
/* 174 */     return this.nivelRem;
/*     */   }
/*     */   
/*     */   public void setNivelRem(EscNivelRemunerativo nivelRem) {
/* 178 */     this.nivelRem = nivelRem;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public List<EscPersDep> getEscPersDepList() {
/* 183 */     return this.escPersDepList;
/*     */   }
/*     */   
/*     */   public void setEscPersDepList(List<EscPersDep> escPersDepList) {
/* 187 */     this.escPersDepList = escPersDepList;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public List<EscRotacion> getEscRotacionesList() {
/* 192 */     return this.escRotacionesList;
/*     */   }
/*     */   
/*     */   public void setEscRotacionesList(List<EscRotacion> escRotacionesList) {
/* 196 */     this.escRotacionesList = escRotacionesList;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public List<EscPromocion> getEscPromocionesList() {
/* 201 */     return this.escPromocionesList;
/*     */   }
/*     */   
/*     */   public void setEscPromocionesList(List<EscPromocion> escPromocionesList) {
/* 205 */     this.escPromocionesList = escPromocionesList;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public List<EscRotacionCas> getEscRotacionesCasList() {
/* 210 */     return this.escRotacionesCasList;
/*     */   }
/*     */   
/*     */   public void setEscRotacionesCasList(List<EscRotacionCas> escRotacionesCasList) {
/* 214 */     this.escRotacionesCasList = escRotacionesCasList;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 219 */     int hash = 0;
/* 220 */     hash += (this.escCapPK != null) ? this.escCapPK.hashCode() : 0;
/* 221 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 227 */     if (!(object instanceof EscCap)) {
/* 228 */       return false;
/*     */     }
/* 230 */     EscCap other = (EscCap)object;
/* 231 */     if ((this.escCapPK == null && other.escCapPK != null) || (this.escCapPK != null && !this.escCapPK.equals(other.escCapPK))) {
/* 232 */       return false;
/*     */     }
/* 234 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 239 */     return (XUtil.isEmpty(this.codigo) ? ("C" + getEscCapPK().getIdCap()) : this.codigo) + ": " + ((this.dependency != null) ? (this.dependency.getAcronym() + "-") : "") + this.cargo;
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/EscCap.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */