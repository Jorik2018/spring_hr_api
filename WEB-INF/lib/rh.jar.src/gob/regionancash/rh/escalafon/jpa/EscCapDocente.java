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
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "esc_cap_docente")
/*     */ public class EscCapDocente
/*     */   implements Serializable {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @EmbeddedId
/*     */   protected EscCapDocentePK escCapDocentePK;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "nro_cargo")
/*     */   private short nroCargo;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "total_necesario")
/*     */   private short totalNecesario;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "previstos")
/*     */   private short previstos;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "nombrados")
/*     */   private short nombrados;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "vacantes")
/*     */   private short vacantes;
/*     */   @Column(name = "observaciones")
/*     */   private String observaciones;
/*     */   @Column(name = "cargo")
/*     */   private String cargo;
/*     */   @Column(name = "codigo")
/*     */   private String codigo;
/*     */   @Column(name = "contratados")
/*     */   private Integer contratados;
/*     */   @JoinColumn(name = "id_categoria", referencedColumnName = "id_categoria")
/*     */   @ManyToOne(optional = false)
/*     */   private EscCategoria categoria;
/*     */   @JoinColumn(name = "id_hist_cap", referencedColumnName = "id_hist_cap")
/*     */   @ManyToOne(optional = false)
/*     */   private EscHistoriaCap idHistCap;
/*     */   @OneToMany(cascade = {CascadeType.ALL}, mappedBy = "escCapDocente")
/*     */   private List<EscPromocionDoc> escPromocionesDocList;
/*     */   @JoinColumn(name = "id_dep", referencedColumnName = "id_dep", insertable = false, updatable = false)
/*     */   @ManyToOne(optional = false)
/*     */   private Dependency dependency;
/*     */   
/*     */   public Dependency getDependency() {
/*  60 */     return this.dependency;
/*     */   }
/*     */   
/*     */   public void setDependency(Dependency dependencia) {
/*  64 */     this.dependency = dependencia;
/*     */   }
/*     */ 
/*     */   
/*     */   public EscCapDocente() {}
/*     */ 
/*     */   
/*     */   public EscCapDocente(EscCapDocentePK escCapDocentePK) {
/*  72 */     this.escCapDocentePK = escCapDocentePK;
/*     */   }
/*     */   
/*     */   public EscCapDocente(EscCapDocentePK escCapDocentePK, short nroCargo, short totalNecesario, short previstos, short nombrados, short vacantes) {
/*  76 */     this.escCapDocentePK = escCapDocentePK;
/*  77 */     this.nroCargo = nroCargo;
/*  78 */     this.totalNecesario = totalNecesario;
/*  79 */     this.previstos = previstos;
/*  80 */     this.nombrados = nombrados;
/*  81 */     this.vacantes = vacantes;
/*     */   }
/*     */   
/*     */   public EscCapDocente(int idCap, int idDep) {
/*  85 */     this.escCapDocentePK = new EscCapDocentePK(idCap, idDep);
/*     */   }
/*     */   
/*     */   public EscCapDocentePK getEscCapDocentePK() {
/*  89 */     return this.escCapDocentePK;
/*     */   }
/*     */   
/*     */   public void setEscCapDocentePK(EscCapDocentePK escCapDocentePK) {
/*  93 */     this.escCapDocentePK = escCapDocentePK;
/*     */   }
/*     */   
/*     */   public short getNroCargo() {
/*  97 */     return this.nroCargo;
/*     */   }
/*     */   
/*     */   public void setNroCargo(short nroCargo) {
/* 101 */     this.nroCargo = nroCargo;
/*     */   }
/*     */   
/*     */   public short getTotalNecesario() {
/* 105 */     return this.totalNecesario;
/*     */   }
/*     */   
/*     */   public void setTotalNecesario(short totalNecesario) {
/* 109 */     this.totalNecesario = totalNecesario;
/*     */   }
/*     */   
/*     */   public short getPrevistos() {
/* 113 */     return this.previstos;
/*     */   }
/*     */   
/*     */   public void setPrevistos(short previstos) {
/* 117 */     this.previstos = previstos;
/*     */   }
/*     */   
/*     */   public short getNombrados() {
/* 121 */     return this.nombrados;
/*     */   }
/*     */   
/*     */   public void setNombrados(short nombrados) {
/* 125 */     this.nombrados = nombrados;
/*     */   }
/*     */   
/*     */   public short getVacantes() {
/* 129 */     return this.vacantes;
/*     */   }
/*     */   
/*     */   public void setVacantes(short vacantes) {
/* 133 */     this.vacantes = vacantes;
/*     */   }
/*     */   
/*     */   public String getObservaciones() {
/* 137 */     return this.observaciones;
/*     */   }
/*     */   
/*     */   public void setObservaciones(String observaciones) {
/* 141 */     this.observaciones = observaciones;
/*     */   }
/*     */   
/*     */   public String getCargo() {
/* 145 */     return this.cargo;
/*     */   }
/*     */   
/*     */   public void setCargo(String cargo) {
/* 149 */     this.cargo = cargo;
/*     */   }
/*     */   
/*     */   public String getCodigo() {
/* 153 */     return this.codigo;
/*     */   }
/*     */   
/*     */   public void setCodigo(String codigo) {
/* 157 */     this.codigo = codigo;
/*     */   }
/*     */   
/*     */   public Integer getContratados() {
/* 161 */     return this.contratados;
/*     */   }
/*     */   
/*     */   public void setContratados(Integer contratados) {
/* 165 */     this.contratados = contratados;
/*     */   }
/*     */   
/*     */   public EscCategoria getCategoria() {
/* 169 */     return this.categoria;
/*     */   }
/*     */   
/*     */   public void setCategoria(EscCategoria idCategoria) {
/* 173 */     this.categoria = idCategoria;
/*     */   }
/*     */   
/*     */   public EscHistoriaCap getIdHistCap() {
/* 177 */     return this.idHistCap;
/*     */   }
/*     */   
/*     */   public void setIdHistCap(EscHistoriaCap idHistCap) {
/* 181 */     this.idHistCap = idHistCap;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public List<EscPromocionDoc> getEscPromocionesDocList() {
/* 186 */     return this.escPromocionesDocList;
/*     */   }
/*     */   
/*     */   public void setEscPromocionesDocList(List<EscPromocionDoc> escPromocionesDocList) {
/* 190 */     this.escPromocionesDocList = escPromocionesDocList;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 195 */     int hash = 0;
/* 196 */     hash += (this.escCapDocentePK != null) ? this.escCapDocentePK.hashCode() : 0;
/* 197 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 203 */     if (!(object instanceof EscCapDocente)) {
/* 204 */       return false;
/*     */     }
/* 206 */     EscCapDocente other = (EscCapDocente)object;
/* 207 */     if ((this.escCapDocentePK == null && other.escCapDocentePK != null) || (this.escCapDocentePK != null && !this.escCapDocentePK.equals(other.escCapDocentePK))) {
/* 208 */       return false;
/*     */     }
/* 210 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 215 */     return "org.jsuns.escalafon.jpa.EscCapDocente[ escCapDocentePK=" + this.escCapDocentePK + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/EscCapDocente.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */