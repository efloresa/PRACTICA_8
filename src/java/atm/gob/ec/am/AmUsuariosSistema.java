/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package atm.gob.ec.am;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author erik.flores
 */
@Entity
@Table(name = "AM_USUARIOS_SISTEMA", catalog = "", schema = "AXISATM")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AmUsuariosSistema.findAll", query = "SELECT a FROM AmUsuariosSistema a")
    , @NamedQuery(name = "AmUsuariosSistema.findByIdUsuario", query = "SELECT a FROM AmUsuariosSistema a WHERE a.idUsuario = :idUsuario")
    , @NamedQuery(name = "AmUsuariosSistema.findByDescripcion", query = "SELECT a FROM AmUsuariosSistema a WHERE a.descripcion = :descripcion")
    , @NamedQuery(name = "AmUsuariosSistema.findByIdEmpresaPorDefecto", query = "SELECT a FROM AmUsuariosSistema a WHERE a.idEmpresaPorDefecto = :idEmpresaPorDefecto")
    , @NamedQuery(name = "AmUsuariosSistema.findByIdImpresora", query = "SELECT a FROM AmUsuariosSistema a WHERE a.idImpresora = :idImpresora")
    , @NamedQuery(name = "AmUsuariosSistema.findBySeguridad", query = "SELECT a FROM AmUsuariosSistema a WHERE a.seguridad = :seguridad")
    , @NamedQuery(name = "AmUsuariosSistema.findByFechaUltimoCambio", query = "SELECT a FROM AmUsuariosSistema a WHERE a.fechaUltimoCambio = :fechaUltimoCambio")
    , @NamedQuery(name = "AmUsuariosSistema.findByTerminalUltimoCambio", query = "SELECT a FROM AmUsuariosSistema a WHERE a.terminalUltimoCambio = :terminalUltimoCambio")
    , @NamedQuery(name = "AmUsuariosSistema.findByPoliticaCambio", query = "SELECT a FROM AmUsuariosSistema a WHERE a.politicaCambio = :politicaCambio")
    , @NamedQuery(name = "AmUsuariosSistema.findByObligatorio1raVez", query = "SELECT a FROM AmUsuariosSistema a WHERE a.obligatorio1raVez = :obligatorio1raVez")
    , @NamedQuery(name = "AmUsuariosSistema.findByFechaUltimaConexion", query = "SELECT a FROM AmUsuariosSistema a WHERE a.fechaUltimaConexion = :fechaUltimaConexion")
    , @NamedQuery(name = "AmUsuariosSistema.findByEstado", query = "SELECT a FROM AmUsuariosSistema a WHERE a.estado = :estado")
    , @NamedQuery(name = "AmUsuariosSistema.findByNumeroDias", query = "SELECT a FROM AmUsuariosSistema a WHERE a.numeroDias = :numeroDias")
    , @NamedQuery(name = "AmUsuariosSistema.findByClave", query = "SELECT a FROM AmUsuariosSistema a WHERE a.clave = :clave")
    , @NamedQuery(name = "AmUsuariosSistema.findByIdPersona", query = "SELECT a FROM AmUsuariosSistema a WHERE a.idPersona = :idPersona")
    , @NamedQuery(name = "AmUsuariosSistema.findByModoConexion", query = "SELECT a FROM AmUsuariosSistema a WHERE a.modoConexion = :modoConexion")
    , @NamedQuery(name = "AmUsuariosSistema.findByCorreo", query = "SELECT a FROM AmUsuariosSistema a WHERE a.correo = :correo")
    , @NamedQuery(name = "AmUsuariosSistema.findByTipoUsuario", query = "SELECT a FROM AmUsuariosSistema a WHERE a.tipoUsuario = :tipoUsuario")
    , @NamedQuery(name = "AmUsuariosSistema.findByDominio", query = "SELECT a FROM AmUsuariosSistema a WHERE a.dominio = :dominio")
    , @NamedQuery(name = "AmUsuariosSistema.findByTiempoInactividad", query = "SELECT a FROM AmUsuariosSistema a WHERE a.tiempoInactividad = :tiempoInactividad")
    , @NamedQuery(name = "AmUsuariosSistema.findByAccionIntentosLogin", query = "SELECT a FROM AmUsuariosSistema a WHERE a.accionIntentosLogin = :accionIntentosLogin")
    , @NamedQuery(name = "AmUsuariosSistema.findByAuditUsuarioIngreso", query = "SELECT a FROM AmUsuariosSistema a WHERE a.auditUsuarioIngreso = :auditUsuarioIngreso")
    , @NamedQuery(name = "AmUsuariosSistema.findByAuditUsuarioModificacion", query = "SELECT a FROM AmUsuariosSistema a WHERE a.auditUsuarioModificacion = :auditUsuarioModificacion")
    , @NamedQuery(name = "AmUsuariosSistema.findByAuditTerminalIngreso", query = "SELECT a FROM AmUsuariosSistema a WHERE a.auditTerminalIngreso = :auditTerminalIngreso")
    , @NamedQuery(name = "AmUsuariosSistema.findByAuditTerminalModificacion", query = "SELECT a FROM AmUsuariosSistema a WHERE a.auditTerminalModificacion = :auditTerminalModificacion")
    , @NamedQuery(name = "AmUsuariosSistema.findByAuditFechaIngreso", query = "SELECT a FROM AmUsuariosSistema a WHERE a.auditFechaIngreso = :auditFechaIngreso")
    , @NamedQuery(name = "AmUsuariosSistema.findByAuditFechaModificacion", query = "SELECT a FROM AmUsuariosSistema a WHERE a.auditFechaModificacion = :auditFechaModificacion")
    , @NamedQuery(name = "AmUsuariosSistema.findByAuditServidorIngreso", query = "SELECT a FROM AmUsuariosSistema a WHERE a.auditServidorIngreso = :auditServidorIngreso")
    , @NamedQuery(name = "AmUsuariosSistema.findByAuditServidorModificacion", query = "SELECT a FROM AmUsuariosSistema a WHERE a.auditServidorModificacion = :auditServidorModificacion")})
public class AmUsuariosSistema implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 10)
    @Column(name = "ID_USUARIO", nullable = false, length = 10)
    private String idUsuario;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 60)
    @Column(nullable = false, length = 60)
    private String descripcion;
    @Size(max = 3)
    @Column(name = "ID_EMPRESA_POR_DEFECTO", length = 3)
    private String idEmpresaPorDefecto;
    @Size(max = 3)
    @Column(name = "ID_IMPRESORA", length = 3)
    private String idImpresora;
    private BigInteger seguridad;
    @Column(name = "FECHA_ULTIMO_CAMBIO")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaUltimoCambio;
    @Size(max = 15)
    @Column(name = "TERMINAL_ULTIMO_CAMBIO", length = 15)
    private String terminalUltimoCambio;
    @Size(max = 1)
    @Column(name = "POLITICA_CAMBIO", length = 1)
    private String politicaCambio;
    @Size(max = 1)
    @Column(name = "OBLIGATORIO_1RA_VEZ", length = 1)
    private String obligatorio1raVez;
    @Column(name = "FECHA_ULTIMA_CONEXION")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaUltimaConexion;
    @Size(max = 1)
    @Column(length = 1)
    private String estado;
    @Column(name = "NUMERO_DIAS")
    private Short numeroDias;
    @Size(max = 50)
    @Column(length = 50)
    private String clave;
    @Column(name = "ID_PERSONA")
    private BigInteger idPersona;
    @Size(max = 1)
    @Column(name = "MODO_CONEXION", length = 1)
    private String modoConexion;
    @Size(max = 100)
    @Column(length = 100)
    private String correo;
    @Size(max = 1)
    @Column(name = "TIPO_USUARIO", length = 1)
    private String tipoUsuario;
    @Size(max = 1)
    @Column(length = 1)
    private String dominio;
    @Column(name = "TIEMPO_INACTIVIDAD")
    private BigInteger tiempoInactividad;
    @Size(max = 1)
    @Column(name = "ACCION_INTENTOS_LOGIN", length = 1)
    private String accionIntentosLogin;
    @Size(max = 20)
    @Column(name = "AUDIT_USUARIO_INGRESO", length = 20)
    private String auditUsuarioIngreso;
    @Size(max = 20)
    @Column(name = "AUDIT_USUARIO_MODIFICACION", length = 20)
    private String auditUsuarioModificacion;
    @Size(max = 20)
    @Column(name = "AUDIT_TERMINAL_INGRESO", length = 20)
    private String auditTerminalIngreso;
    @Size(max = 20)
    @Column(name = "AUDIT_TERMINAL_MODIFICACION", length = 20)
    private String auditTerminalModificacion;
    @Column(name = "AUDIT_FECHA_INGRESO")
    @Temporal(TemporalType.TIMESTAMP)
    private Date auditFechaIngreso;
    @Column(name = "AUDIT_FECHA_MODIFICACION")
    @Temporal(TemporalType.TIMESTAMP)
    private Date auditFechaModificacion;
    @Size(max = 20)
    @Column(name = "AUDIT_SERVIDOR_INGRESO", length = 20)
    private String auditServidorIngreso;
    @Size(max = 20)
    @Column(name = "AUDIT_SERVIDOR_MODIFICACION", length = 20)
    private String auditServidorModificacion;

    public AmUsuariosSistema() {
    }

    public AmUsuariosSistema(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public AmUsuariosSistema(String idUsuario, String descripcion) {
        this.idUsuario = idUsuario;
        this.descripcion = descripcion;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getIdEmpresaPorDefecto() {
        return idEmpresaPorDefecto;
    }

    public void setIdEmpresaPorDefecto(String idEmpresaPorDefecto) {
        this.idEmpresaPorDefecto = idEmpresaPorDefecto;
    }

    public String getIdImpresora() {
        return idImpresora;
    }

    public void setIdImpresora(String idImpresora) {
        this.idImpresora = idImpresora;
    }

    public BigInteger getSeguridad() {
        return seguridad;
    }

    public void setSeguridad(BigInteger seguridad) {
        this.seguridad = seguridad;
    }

    public Date getFechaUltimoCambio() {
        return fechaUltimoCambio;
    }

    public void setFechaUltimoCambio(Date fechaUltimoCambio) {
        this.fechaUltimoCambio = fechaUltimoCambio;
    }

    public String getTerminalUltimoCambio() {
        return terminalUltimoCambio;
    }

    public void setTerminalUltimoCambio(String terminalUltimoCambio) {
        this.terminalUltimoCambio = terminalUltimoCambio;
    }

    public String getPoliticaCambio() {
        return politicaCambio;
    }

    public void setPoliticaCambio(String politicaCambio) {
        this.politicaCambio = politicaCambio;
    }

    public String getObligatorio1raVez() {
        return obligatorio1raVez;
    }

    public void setObligatorio1raVez(String obligatorio1raVez) {
        this.obligatorio1raVez = obligatorio1raVez;
    }

    public Date getFechaUltimaConexion() {
        return fechaUltimaConexion;
    }

    public void setFechaUltimaConexion(Date fechaUltimaConexion) {
        this.fechaUltimaConexion = fechaUltimaConexion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Short getNumeroDias() {
        return numeroDias;
    }

    public void setNumeroDias(Short numeroDias) {
        this.numeroDias = numeroDias;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public BigInteger getIdPersona() {
        return idPersona;
    }

    public void setIdPersona(BigInteger idPersona) {
        this.idPersona = idPersona;
    }

    public String getModoConexion() {
        return modoConexion;
    }

    public void setModoConexion(String modoConexion) {
        this.modoConexion = modoConexion;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTipoUsuario() {
        return tipoUsuario;
    }

    public void setTipoUsuario(String tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }

    public String getDominio() {
        return dominio;
    }

    public void setDominio(String dominio) {
        this.dominio = dominio;
    }

    public BigInteger getTiempoInactividad() {
        return tiempoInactividad;
    }

    public void setTiempoInactividad(BigInteger tiempoInactividad) {
        this.tiempoInactividad = tiempoInactividad;
    }

    public String getAccionIntentosLogin() {
        return accionIntentosLogin;
    }

    public void setAccionIntentosLogin(String accionIntentosLogin) {
        this.accionIntentosLogin = accionIntentosLogin;
    }

    public String getAuditUsuarioIngreso() {
        return auditUsuarioIngreso;
    }

    public void setAuditUsuarioIngreso(String auditUsuarioIngreso) {
        this.auditUsuarioIngreso = auditUsuarioIngreso;
    }

    public String getAuditUsuarioModificacion() {
        return auditUsuarioModificacion;
    }

    public void setAuditUsuarioModificacion(String auditUsuarioModificacion) {
        this.auditUsuarioModificacion = auditUsuarioModificacion;
    }

    public String getAuditTerminalIngreso() {
        return auditTerminalIngreso;
    }

    public void setAuditTerminalIngreso(String auditTerminalIngreso) {
        this.auditTerminalIngreso = auditTerminalIngreso;
    }

    public String getAuditTerminalModificacion() {
        return auditTerminalModificacion;
    }

    public void setAuditTerminalModificacion(String auditTerminalModificacion) {
        this.auditTerminalModificacion = auditTerminalModificacion;
    }

    public Date getAuditFechaIngreso() {
        return auditFechaIngreso;
    }

    public void setAuditFechaIngreso(Date auditFechaIngreso) {
        this.auditFechaIngreso = auditFechaIngreso;
    }

    public Date getAuditFechaModificacion() {
        return auditFechaModificacion;
    }

    public void setAuditFechaModificacion(Date auditFechaModificacion) {
        this.auditFechaModificacion = auditFechaModificacion;
    }

    public String getAuditServidorIngreso() {
        return auditServidorIngreso;
    }

    public void setAuditServidorIngreso(String auditServidorIngreso) {
        this.auditServidorIngreso = auditServidorIngreso;
    }

    public String getAuditServidorModificacion() {
        return auditServidorModificacion;
    }

    public void setAuditServidorModificacion(String auditServidorModificacion) {
        this.auditServidorModificacion = auditServidorModificacion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idUsuario != null ? idUsuario.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AmUsuariosSistema)) {
            return false;
        }
        AmUsuariosSistema other = (AmUsuariosSistema) object;
        if ((this.idUsuario == null && other.idUsuario != null) || (this.idUsuario != null && !this.idUsuario.equals(other.idUsuario))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "atm.gob.ec.am.AmUsuariosSistema[ idUsuario=" + idUsuario + " ]";
    }
    
}
