import React, { useEffect, useState } from 'react'
import api from '../api'

export default function VotoForm() {
  const [pautas, setPautas] = useState([])
  const [pautaId, setPautaId] = useState('')
  const [associadoId, setAssociadoId] = useState('')
  const [cpf, setCpf] = useState('')
  const [opcao, setOpcao] = useState('SIM')
  const [msg, setMsg] = useState('')

  const load = async () => {
    const res = await api.get('/pautas')
    setPautas(res.data)
    if(res.data.length && !pautaId) setPautaId(res.data[0].id)
  }

  useEffect(()=>{ load() }, [])

  const handleVotar = async (e) => {
    e.preventDefault()
    try {
      await api.post('/votos', { pautaId: Number(pautaId), associadoId, opcao, cpf })
      setMsg('Voto enviado')
      setAssociadoId('')
      setCpf('')
      setTimeout(()=>setMsg(''),2000)
    } catch (err) {
      setMsg(err?.response?.data || 'Erro ao votar')
    }
  }

  return (
    <div>
      <h2 className="text-xl font-semibold mb-2">Votar</h2>
      <form onSubmit={handleVotar} className="flex flex-col gap-2">
        <select className="border p-2 rounded" value={pautaId} onChange={e=>setPautaId(e.target.value)}>
          {pautas.map(p => <option key={p.id} value={p.id}>{p.titulo}</option>)}
        </select>
        <input className="border p-2 rounded" placeholder="Seu id de associado" value={associadoId} onChange={e=>setAssociadoId(e.target.value)} required />
        <input className="border p-2 rounded" placeholder="CPF (opcional)" value={cpf} onChange={e=>setCpf(e.target.value)} />
        <div className="flex gap-2">
          <label className="flex items-center gap-2"><input type="radio" checked={opcao==='SIM'} onChange={()=>setOpcao('SIM')} /> SIM</label>
          <label className="flex items-center gap-2"><input type="radio" checked={opcao==='NAO'} onChange={()=>setOpcao('NAO')} /> NAO</label>
        </div>
        <button className="bg-indigo-600 text-white p-2 rounded">Votar</button>
      </form>
      {msg && <p className="mt-2 text-sm">{msg}</p>}
    </div>
  )
}
